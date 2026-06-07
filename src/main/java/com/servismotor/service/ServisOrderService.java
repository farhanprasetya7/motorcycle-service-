package com.servismotor.service;

import com.servismotor.dto.DetailServisRequest;
import com.servismotor.dto.ServisOrderRequest;
import com.servismotor.dto.UpdateStatusRequest;
import com.servismotor.model.*;
import com.servismotor.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class ServisOrderService {

    private final ServisOrderRepository servisOrderRepository;
    private final MotorRepository motorRepository;
    private final MekanikRepository mekanikRepository;
    private final DetailServisRepository detailServisRepository;

    public ServisOrderService(ServisOrderRepository servisOrderRepository,
                              MotorRepository motorRepository,
                              MekanikRepository mekanikRepository,
                              DetailServisRepository detailServisRepository) {
        this.servisOrderRepository = servisOrderRepository;
        this.motorRepository = motorRepository;
        this.mekanikRepository = mekanikRepository;
        this.detailServisRepository = detailServisRepository;
    }

    public List<ServisOrder> findAll() { return servisOrderRepository.findAll(); }

    public ServisOrder findById(Long id) {
        return servisOrderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order tidak ditemukan dengan id: " + id));
    }

    public List<ServisOrder> findByStatus(String status) {
        try {
            ServisOrder.Status s = ServisOrder.Status.valueOf(status.toUpperCase());
            return servisOrderRepository.findByStatus(s);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Status tidak valid: " + status + ". Gunakan: MENUNGGU, DIKERJAKAN, SELESAI, DIBATALKAN");
        }
    }

    public List<ServisOrder> findByMotor(Long motorId) {
        return servisOrderRepository.findByMotorId(motorId);
    }

    public ServisOrder create(ServisOrderRequest request) {
        Motor motor = motorRepository.findById(request.getMotorId())
            .orElseThrow(() -> new RuntimeException("Motor tidak ditemukan"));

        ServisOrder order = ServisOrder.builder()
            .nomorOrder(generateNomorOrder())
            .motor(motor)
            .status(ServisOrder.Status.MENUNGGU)
            .keluhan(request.getKeluhan())
            .tanggalMasuk(LocalDateTime.now())
            .totalBiaya(BigDecimal.ZERO)
            .build();

        if (request.getMekanikId() != null) {
            Mekanik mekanik = mekanikRepository.findById(request.getMekanikId())
                .orElseThrow(() -> new RuntimeException("Mekanik tidak ditemukan"));
            order.setMekanik(mekanik);
        }

        ServisOrder saved = servisOrderRepository.save(order);

        if (request.getDetailServis() != null && !request.getDetailServis().isEmpty()) {
            List<DetailServis> details = new ArrayList<>();
            BigDecimal total = BigDecimal.ZERO;

            for (DetailServisRequest d : request.getDetailServis()) {
                DetailServis detail = DetailServis.builder()
                    .servisOrder(saved)
                    .tipeItem(d.getTipeItem())
                    .namaItem(d.getNamaItem())
                    .jumlah(d.getJumlah())
                    .hargaSatuan(d.getHargaSatuan())
                    .build();
                detail.calculateSubtotal();
                details.add(detail);
                total = total.add(d.getHargaSatuan().multiply(BigDecimal.valueOf(d.getJumlah())));
            }

            detailServisRepository.saveAll(details);
            saved.setTotalBiaya(total);
            servisOrderRepository.save(saved);
        }

        return saved;
    }

    public ServisOrder updateStatus(Long id, UpdateStatusRequest request) {
        ServisOrder order = findById(id);
        try {
            ServisOrder.Status status = ServisOrder.Status.valueOf(request.getStatus().toUpperCase());
            order.setStatus(status);
            if (request.getDiagnosa() != null) {
                order.setDiagnosa(request.getDiagnosa());
            }
            if (status == ServisOrder.Status.SELESAI) {
                order.setTanggalSelesai(LocalDateTime.now());
            }
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Status tidak valid: " + request.getStatus());
        }
        return servisOrderRepository.save(order);
    }

    public void delete(Long id) {
        findById(id);
        servisOrderRepository.deleteById(id);
    }

    public long countByStatus(ServisOrder.Status status) {
        return servisOrderRepository.countByStatus(status);
    }

    public BigDecimal getPendapatanBulanIni() {
        YearMonth bulanIni = YearMonth.now();
        LocalDateTime start = bulanIni.atDay(1).atStartOfDay();
        LocalDateTime end = bulanIni.atEndOfMonth().atTime(23, 59, 59);
        BigDecimal result = servisOrderRepository.sumPendapatanBetween(start, end);
        return result != null ? result : BigDecimal.ZERO;
    }

    // Generate nomor order unik: SRV-YYYYMMDD-XXXX (urutan per hari)
    private String generateNomorOrder() {
        String prefix = "SRV-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + "-";
        // Cari nomor urut berikutnya dengan cek DB
        int counter = 1;
        String nomorOrder;
        do {
            nomorOrder = prefix + String.format("%04d", counter);
            counter++;
        } while (servisOrderRepository.countByNomorOrder(nomorOrder) > 0);
        return nomorOrder;
    }
}

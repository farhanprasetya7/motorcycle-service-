package com.servismotor.config;

import com.servismotor.model.*;
import com.servismotor.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PelangganRepository pelangganRepository;
    private final MotorRepository motorRepository;
    private final MekanikRepository mekanikRepository;
    private final ServisOrderRepository servisOrderRepository;
    private final DetailServisRepository detailServisRepository;

    public DataInitializer(PelangganRepository pelangganRepository,
                           MotorRepository motorRepository,
                           MekanikRepository mekanikRepository,
                           ServisOrderRepository servisOrderRepository,
                           DetailServisRepository detailServisRepository) {
        this.pelangganRepository = pelangganRepository;
        this.motorRepository = motorRepository;
        this.mekanikRepository = mekanikRepository;
        this.servisOrderRepository = servisOrderRepository;
        this.detailServisRepository = detailServisRepository;
    }

    @Override
    public void run(String... args) {
        // Hanya isi data jika database benar-benar kosong
        if (pelangganRepository.count() > 0) {
            System.out.println("✅ Data sudah ada, skip inisialisasi.");
            System.out.println("🚀 Aplikasi Servis Motor berjalan di http://localhost:8080");
            return;
        }

        System.out.println("📦 Database kosong, mengisi data awal...");

        // Seed Pelanggan
        Pelanggan p1 = pelangganRepository.save(Pelanggan.builder()
            .nama("Budi Santoso").noTelepon("081234567890").alamat("Jl. Merdeka No. 1, Bandung").build());
        Pelanggan p2 = pelangganRepository.save(Pelanggan.builder()
            .nama("Dewi Rahayu").noTelepon("082345678901").alamat("Jl. Sudirman No. 5, Bandung").build());
        Pelanggan p3 = pelangganRepository.save(Pelanggan.builder()
            .nama("Ahmad Fauzi").noTelepon("083456789012").alamat("Jl. Pasteur No. 10, Bandung").build());

        // Seed Motor
        Motor m1 = motorRepository.save(Motor.builder()
            .merk("Honda").tipe("Beat").nomorPlat("D 1234 ABC")
            .tahunPembuatan(2020).pelanggan(p1).build());
        Motor m2 = motorRepository.save(Motor.builder()
            .merk("Yamaha").tipe("NMAX").nomorPlat("D 5678 DEF")
            .tahunPembuatan(2021).pelanggan(p2).build());
        Motor m3 = motorRepository.save(Motor.builder()
            .merk("Honda").tipe("Vario 125").nomorPlat("D 9012 GHI")
            .tahunPembuatan(2019).pelanggan(p3).build());

        // Seed Mekanik
        Mekanik mek1 = mekanikRepository.save(Mekanik.builder()
            .nama("Agus Wijaya").noTelepon("081111222233").spesialisasi("Mesin & Transmisi").status(Mekanik.Status.AKTIF).build());
        Mekanik mek2 = mekanikRepository.save(Mekanik.builder()
            .nama("Rudi Hartono").noTelepon("082222333344").spesialisasi("Kelistrikan & CVT").status(Mekanik.Status.AKTIF).build());

        // Seed ServisOrder
        ServisOrder so1 = servisOrderRepository.save(ServisOrder.builder()
            .nomorOrder("SRV-20240601001").motor(m1).mekanik(mek1)
            .status(ServisOrder.Status.SELESAI).keluhan("Mesin brebet saat panas")
            .diagnosa("Karburator kotor, filter udara diganti")
            .tanggalMasuk(LocalDateTime.now().minusDays(5))
            .tanggalSelesai(LocalDateTime.now().minusDays(4))
            .totalBiaya(new BigDecimal("185000")).build());

        ServisOrder so2 = servisOrderRepository.save(ServisOrder.builder()
            .nomorOrder("SRV-20240602001").motor(m2).mekanik(mek2)
            .status(ServisOrder.Status.DIKERJAKAN).keluhan("CVT bunyi kasar")
            .tanggalMasuk(LocalDateTime.now().minusDays(1))
            .totalBiaya(new BigDecimal("350000")).build());

        servisOrderRepository.save(ServisOrder.builder()
            .nomorOrder("SRV-20240603001").motor(m3)
            .status(ServisOrder.Status.MENUNGGU).keluhan("Rem depan kurang pakem")
            .tanggalMasuk(LocalDateTime.now())
            .totalBiaya(BigDecimal.ZERO).build());

        // Seed Detail Servis for so1
        detailServisRepository.saveAll(Arrays.asList(
            DetailServis.builder().servisOrder(so1).tipeItem(DetailServis.TipeItem.JASA)
                .namaItem("Ganti Oli Mesin").jumlah(1).hargaSatuan(new BigDecimal("50000"))
                .subtotal(new BigDecimal("50000")).build(),
            DetailServis.builder().servisOrder(so1).tipeItem(DetailServis.TipeItem.SPAREPART)
                .namaItem("Filter Udara Honda Beat").jumlah(1).hargaSatuan(new BigDecimal("85000"))
                .subtotal(new BigDecimal("85000")).build(),
            DetailServis.builder().servisOrder(so1).tipeItem(DetailServis.TipeItem.JASA)
                .namaItem("Servis Karburator").jumlah(1).hargaSatuan(new BigDecimal("50000"))
                .subtotal(new BigDecimal("50000")).build()
        ));

        System.out.println("✅ Data awal berhasil dimuat!");
        System.out.println("🚀 Aplikasi Servis Motor berjalan di http://localhost:8080");
        System.out.println("📊 H2 Console: http://localhost:8080/h2-console");
        System.out.println("📋 API Docs: lihat README.md");
    }
}

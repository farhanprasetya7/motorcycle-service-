package com.servismotor.service;

import com.servismotor.dto.MotorRequest;
import com.servismotor.model.Motor;
import com.servismotor.model.Pelanggan;
import com.servismotor.repository.MotorRepository;
import com.servismotor.repository.PelangganRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MotorService {

    private final MotorRepository motorRepository;
    private final PelangganRepository pelangganRepository;

    public MotorService(MotorRepository motorRepository, PelangganRepository pelangganRepository) {
        this.motorRepository = motorRepository;
        this.pelangganRepository = pelangganRepository;
    }

    public List<Motor> findAll() { return motorRepository.findAll(); }

    public Motor findById(Long id) {
        return motorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Motor tidak ditemukan dengan id: " + id));
    }

    public List<Motor> findByPelanggan(Long pelangganId) {
        return motorRepository.findByPelangganId(pelangganId);
    }

    public Motor create(MotorRequest request) {
        if (motorRepository.existsByNomorPlat(request.getNomorPlat())) {
            throw new RuntimeException("Nomor plat sudah terdaftar: " + request.getNomorPlat());
        }
        Pelanggan pelanggan = pelangganRepository.findById(request.getPelangganId())
            .orElseThrow(() -> new RuntimeException("Pelanggan tidak ditemukan"));

        Motor motor = Motor.builder()
            .merk(request.getMerk())
            .tipe(request.getTipe())
            .nomorPlat(request.getNomorPlat().toUpperCase())
            .tahunPembuatan(request.getTahunPembuatan())
            .nomorRangka(request.getNomorRangka())
            .nomorMesin(request.getNomorMesin())
            .pelanggan(pelanggan)
            .build();
        return motorRepository.save(motor);
    }

    public Motor update(Long id, MotorRequest request) {
        Motor motor = findById(id);
        motor.setMerk(request.getMerk());
        motor.setTipe(request.getTipe());
        motor.setNomorPlat(request.getNomorPlat().toUpperCase());
        motor.setTahunPembuatan(request.getTahunPembuatan());
        motor.setNomorRangka(request.getNomorRangka());
        motor.setNomorMesin(request.getNomorMesin());
        return motorRepository.save(motor);
    }

    public void delete(Long id) {
        findById(id);
        motorRepository.deleteById(id);
    }

    public long count() { return motorRepository.count(); }
}

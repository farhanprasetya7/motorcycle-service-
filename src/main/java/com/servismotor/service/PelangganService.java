package com.servismotor.service;

import com.servismotor.dto.PelangganRequest;
import com.servismotor.model.Pelanggan;
import com.servismotor.repository.PelangganRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PelangganService {

    private final PelangganRepository pelangganRepository;

    public PelangganService(PelangganRepository pelangganRepository) {
        this.pelangganRepository = pelangganRepository;
    }

    public List<Pelanggan> findAll() {
        return pelangganRepository.findAll();
    }

    public Pelanggan findById(Long id) {
        return pelangganRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Pelanggan tidak ditemukan dengan id: " + id));
    }

    public List<Pelanggan> findByNama(String nama) {
        return pelangganRepository.findByNamaContainingIgnoreCase(nama);
    }

    public Pelanggan create(PelangganRequest request) {
        if (pelangganRepository.existsByNoTelepon(request.getNoTelepon())) {
            throw new RuntimeException("Nomor telepon sudah terdaftar: " + request.getNoTelepon());
        }
        Pelanggan pelanggan = Pelanggan.builder()
            .nama(request.getNama())
            .noTelepon(request.getNoTelepon())
            .alamat(request.getAlamat())
            .build();
        return pelangganRepository.save(pelanggan);
    }

    public Pelanggan update(Long id, PelangganRequest request) {
        Pelanggan pelanggan = findById(id);
        pelanggan.setNama(request.getNama());
        pelanggan.setNoTelepon(request.getNoTelepon());
        pelanggan.setAlamat(request.getAlamat());
        return pelangganRepository.save(pelanggan);
    }

    public void delete(Long id) {
        findById(id);
        pelangganRepository.deleteById(id);
    }

    public long count() {
        return pelangganRepository.count();
    }
}

package com.servismotor.service;

import com.servismotor.dto.MekanikRequest;
import com.servismotor.model.Mekanik;
import com.servismotor.repository.MekanikRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MekanikService {

    private final MekanikRepository mekanikRepository;

    public MekanikService(MekanikRepository mekanikRepository) {
        this.mekanikRepository = mekanikRepository;
    }

    public List<Mekanik> findAll() { return mekanikRepository.findAll(); }

    public List<Mekanik> findAktif() {
        return mekanikRepository.findByStatus(Mekanik.Status.AKTIF);
    }

    public Mekanik findById(Long id) {
        return mekanikRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Mekanik tidak ditemukan dengan id: " + id));
    }

    public Mekanik create(MekanikRequest request) {
        Mekanik mekanik = Mekanik.builder()
            .nama(request.getNama())
            .noTelepon(request.getNoTelepon())
            .spesialisasi(request.getSpesialisasi())
            .status(Mekanik.Status.AKTIF)
            .build();
        return mekanikRepository.save(mekanik);
    }

    public Mekanik update(Long id, MekanikRequest request) {
        Mekanik mekanik = findById(id);
        mekanik.setNama(request.getNama());
        mekanik.setNoTelepon(request.getNoTelepon());
        mekanik.setSpesialisasi(request.getSpesialisasi());
        return mekanikRepository.save(mekanik);
    }

    public Mekanik toggleStatus(Long id) {
        Mekanik mekanik = findById(id);
        mekanik.setStatus(mekanik.getStatus() == Mekanik.Status.AKTIF
            ? Mekanik.Status.TIDAK_AKTIF : Mekanik.Status.AKTIF);
        return mekanikRepository.save(mekanik);
    }

    public void delete(Long id) {
        findById(id);
        mekanikRepository.deleteById(id);
    }
}

package com.servismotor.repository;

import com.servismotor.model.Pelanggan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PelangganRepository extends JpaRepository<Pelanggan, Long> {
    List<Pelanggan> findByNamaContainingIgnoreCase(String nama);
    Optional<Pelanggan> findByNoTelepon(String noTelepon);
    boolean existsByNoTelepon(String noTelepon);
}

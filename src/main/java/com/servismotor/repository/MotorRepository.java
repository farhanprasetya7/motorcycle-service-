package com.servismotor.repository;

import com.servismotor.model.Motor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MotorRepository extends JpaRepository<Motor, Long> {
    List<Motor> findByPelangganId(Long pelangganId);
    Optional<Motor> findByNomorPlat(String nomorPlat);
    boolean existsByNomorPlat(String nomorPlat);
    List<Motor> findByMerkContainingIgnoreCase(String merk);
}

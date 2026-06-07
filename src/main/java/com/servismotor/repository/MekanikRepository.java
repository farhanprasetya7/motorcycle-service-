package com.servismotor.repository;

import com.servismotor.model.Mekanik;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MekanikRepository extends JpaRepository<Mekanik, Long> {
    List<Mekanik> findByStatus(Mekanik.Status status);
    List<Mekanik> findByNamaContainingIgnoreCase(String nama);
}

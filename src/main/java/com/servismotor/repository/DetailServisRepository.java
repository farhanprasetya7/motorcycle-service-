package com.servismotor.repository;

import com.servismotor.model.DetailServis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DetailServisRepository extends JpaRepository<DetailServis, Long> {
    List<DetailServis> findByServisOrderId(Long servisOrderId);
    void deleteByServisOrderId(Long servisOrderId);
}

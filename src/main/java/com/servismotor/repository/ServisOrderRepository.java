package com.servismotor.repository;

import com.servismotor.model.ServisOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ServisOrderRepository extends JpaRepository<ServisOrder, Long> {
    Optional<ServisOrder> findByNomorOrder(String nomorOrder);
    List<ServisOrder> findByStatus(ServisOrder.Status status);
    List<ServisOrder> findByMotorId(Long motorId);
    List<ServisOrder> findByMekanikId(Long mekanikId);

    @Query("SELECT s FROM ServisOrder s WHERE s.tanggalMasuk BETWEEN :start AND :end")
    List<ServisOrder> findByTanggalMasukBetween(
        @Param("start") LocalDateTime start,
        @Param("end") LocalDateTime end
    );

    @Query("SELECT COUNT(s) FROM ServisOrder s WHERE s.status = :status")
    long countByStatus(@Param("status") ServisOrder.Status status);

    @Query("SELECT COALESCE(SUM(s.totalBiaya), 0) FROM ServisOrder s WHERE s.status = 'SELESAI' AND s.tanggalSelesai BETWEEN :start AND :end")
    BigDecimal sumPendapatanBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    @Query("SELECT COUNT(s) FROM ServisOrder s WHERE s.nomorOrder = :nomorOrder")
    long countByNomorOrder(@Param("nomorOrder") String nomorOrder);
}

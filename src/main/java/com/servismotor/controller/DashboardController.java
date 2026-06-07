package com.servismotor.controller;

import com.servismotor.dto.ApiResponse;
import com.servismotor.dto.DashboardStats;
import com.servismotor.model.ServisOrder;
import com.servismotor.service.MotorService;
import com.servismotor.service.PelangganService;
import com.servismotor.service.ServisOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final PelangganService pelangganService;
    private final MotorService motorService;
    private final ServisOrderService servisOrderService;

    public DashboardController(PelangganService pelangganService,
                               MotorService motorService,
                               ServisOrderService servisOrderService) {
        this.pelangganService = pelangganService;
        this.motorService = motorService;
        this.servisOrderService = servisOrderService;
    }

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<DashboardStats>> getStats() {
        DashboardStats stats = DashboardStats.builder()
            .totalPelanggan(pelangganService.count())
            .totalMotor(motorService.count())
            .orderMenunggu(servisOrderService.countByStatus(ServisOrder.Status.MENUNGGU))
            .orderDikerjakan(servisOrderService.countByStatus(ServisOrder.Status.DIKERJAKAN))
            .orderSelesai(servisOrderService.countByStatus(ServisOrder.Status.SELESAI))
            .pendapatanBulanIni(servisOrderService.getPendapatanBulanIni())  // fix: dihitung dari DB
            .build();
        return ResponseEntity.ok(ApiResponse.success(stats, "Berhasil mendapatkan statistik"));
    }
}

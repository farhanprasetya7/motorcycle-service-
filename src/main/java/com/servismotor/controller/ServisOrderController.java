package com.servismotor.controller;

import com.servismotor.dto.*;
import com.servismotor.model.ServisOrder;
import com.servismotor.service.ServisOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servis-order")
@CrossOrigin(origins = "*")
public class ServisOrderController {

    private final ServisOrderService servisOrderService;

    public ServisOrderController(ServisOrderService servisOrderService) {
        this.servisOrderService = servisOrderService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ServisOrder>>> findAll(
        @RequestParam(required = false) String status,
        @RequestParam(required = false) Long motorId) {
        List<ServisOrder> result;
        if (status != null) {
            result = servisOrderService.findByStatus(status);
        } else if (motorId != null) {
            result = servisOrderService.findByMotor(motorId);
        } else {
            result = servisOrderService.findAll();
        }
        return ResponseEntity.ok(ApiResponse.success(result, "Berhasil mendapatkan data order servis"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ServisOrder>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(servisOrderService.findById(id), "Berhasil"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ServisOrder>> create(@RequestBody ServisOrderRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
            servisOrderService.create(request), "Order servis berhasil dibuat"));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<ServisOrder>> updateStatus(
        @PathVariable Long id, @RequestBody UpdateStatusRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
            servisOrderService.updateStatus(id, request), "Status order berhasil diupdate"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        servisOrderService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Order berhasil dihapus"));
    }
}

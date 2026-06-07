package com.servismotor.controller;

import com.servismotor.dto.*;
import com.servismotor.model.Motor;
import com.servismotor.service.MotorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/motor")
@CrossOrigin(origins = "*")
public class MotorController {

    private final MotorService motorService;

    public MotorController(MotorService motorService) {
        this.motorService = motorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Motor>>> findAll(
        @RequestParam(required = false) Long pelangganId) {
        List<Motor> result = pelangganId != null
            ? motorService.findByPelanggan(pelangganId)
            : motorService.findAll();
        return ResponseEntity.ok(ApiResponse.success(result, "Berhasil mendapatkan data motor"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Motor>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(motorService.findById(id), "Berhasil"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Motor>> create(@RequestBody MotorRequest request) {
        return ResponseEntity.ok(ApiResponse.success(motorService.create(request), "Motor berhasil ditambahkan"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Motor>> update(
        @PathVariable Long id, @RequestBody MotorRequest request) {
        return ResponseEntity.ok(ApiResponse.success(motorService.update(id, request), "Motor berhasil diupdate"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        motorService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Motor berhasil dihapus"));
    }
}

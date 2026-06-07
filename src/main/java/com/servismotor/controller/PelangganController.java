package com.servismotor.controller;

import com.servismotor.dto.*;
import com.servismotor.model.Pelanggan;
import com.servismotor.service.PelangganService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pelanggan")
@CrossOrigin(origins = "*")
public class PelangganController {

    private final PelangganService pelangganService;

    public PelangganController(PelangganService pelangganService) {
        this.pelangganService = pelangganService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Pelanggan>>> findAll(
        @RequestParam(required = false) String nama) {
        List<Pelanggan> result = nama != null
            ? pelangganService.findByNama(nama)
            : pelangganService.findAll();
        return ResponseEntity.ok(ApiResponse.success(result, "Berhasil mendapatkan data pelanggan"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Pelanggan>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(pelangganService.findById(id), "Berhasil"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Pelanggan>> create(@RequestBody PelangganRequest request) {
        return ResponseEntity.ok(ApiResponse.success(pelangganService.create(request), "Pelanggan berhasil ditambahkan"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Pelanggan>> update(
        @PathVariable Long id, @RequestBody PelangganRequest request) {
        return ResponseEntity.ok(ApiResponse.success(pelangganService.update(id, request), "Pelanggan berhasil diupdate"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        pelangganService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Pelanggan berhasil dihapus"));
    }
}

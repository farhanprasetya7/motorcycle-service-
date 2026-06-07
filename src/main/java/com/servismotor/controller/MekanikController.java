package com.servismotor.controller;

import com.servismotor.dto.*;
import com.servismotor.model.Mekanik;
import com.servismotor.service.MekanikService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mekanik")
@CrossOrigin(origins = "*")
public class MekanikController {

    private final MekanikService mekanikService;

    public MekanikController(MekanikService mekanikService) {
        this.mekanikService = mekanikService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Mekanik>>> findAll(
        @RequestParam(required = false) Boolean aktif) {
        List<Mekanik> result = Boolean.TRUE.equals(aktif)
            ? mekanikService.findAktif()
            : mekanikService.findAll();
        return ResponseEntity.ok(ApiResponse.success(result, "Berhasil mendapatkan data mekanik"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Mekanik>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(mekanikService.findById(id), "Berhasil"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Mekanik>> create(@RequestBody MekanikRequest request) {
        return ResponseEntity.ok(ApiResponse.success(mekanikService.create(request), "Mekanik berhasil ditambahkan"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Mekanik>> update(
        @PathVariable Long id, @RequestBody MekanikRequest request) {
        return ResponseEntity.ok(ApiResponse.success(mekanikService.update(id, request), "Mekanik berhasil diupdate"));
    }

    @PatchMapping("/{id}/toggle-status")
    public ResponseEntity<ApiResponse<Mekanik>> toggleStatus(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(mekanikService.toggleStatus(id), "Status mekanik berhasil diubah"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        mekanikService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Mekanik berhasil dihapus"));
    }
}

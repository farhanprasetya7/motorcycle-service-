package com.servismotor.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "mekanik")
public class Mekanik {

    public enum Status {
        AKTIF, TIDAK_AKTIF
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nama mekanik tidak boleh kosong")
    @Column(nullable = false)
    private String nama;

    @Column(name = "no_telepon")
    private String noTelepon;

    @Column
    private String spesialisasi;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Mekanik() {}

    private Mekanik(Builder builder) {
        this.nama = builder.nama;
        this.noTelepon = builder.noTelepon;
        this.spesialisasi = builder.spesialisasi;
        this.status = builder.status;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String nama;
        private String noTelepon;
        private String spesialisasi;
        private Status status;

        public Builder nama(String nama) { this.nama = nama; return this; }
        public Builder noTelepon(String noTelepon) { this.noTelepon = noTelepon; return this; }
        public Builder spesialisasi(String spesialisasi) { this.spesialisasi = spesialisasi; return this; }
        public Builder status(Status status) { this.status = status; return this; }
        public Mekanik build() { return new Mekanik(this); }
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) status = Status.AKTIF;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getNoTelepon() { return noTelepon; }
    public void setNoTelepon(String noTelepon) { this.noTelepon = noTelepon; }
    public String getSpesialisasi() { return spesialisasi; }
    public void setSpesialisasi(String spesialisasi) { this.spesialisasi = spesialisasi; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

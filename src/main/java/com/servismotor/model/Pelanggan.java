package com.servismotor.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "pelanggan")
public class Pelanggan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nama tidak boleh kosong")
    @Column(nullable = false)
    private String nama;

    @NotBlank(message = "Nomor telepon tidak boleh kosong")
    @Column(name = "no_telepon", nullable = false)
    private String noTelepon;

    @Column
    private String alamat;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @JsonIgnore
    @OneToMany(mappedBy = "pelanggan", cascade = CascadeType.ALL)
    private List<Motor> motors;

    public Pelanggan() {}

    private Pelanggan(Builder builder) {
        this.nama = builder.nama;
        this.noTelepon = builder.noTelepon;
        this.alamat = builder.alamat;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String nama;
        private String noTelepon;
        private String alamat;

        public Builder nama(String nama) { this.nama = nama; return this; }
        public Builder noTelepon(String noTelepon) { this.noTelepon = noTelepon; return this; }
        public Builder alamat(String alamat) { this.alamat = alamat; return this; }
        public Pelanggan build() { return new Pelanggan(this); }
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() { updatedAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getNoTelepon() { return noTelepon; }
    public void setNoTelepon(String noTelepon) { this.noTelepon = noTelepon; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public List<Motor> getMotors() { return motors; }
    public void setMotors(List<Motor> motors) { this.motors = motors; }
}

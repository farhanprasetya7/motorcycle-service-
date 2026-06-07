package com.servismotor.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "servis_order")
public class ServisOrder {

    public enum Status { MENUNGGU, DIKERJAKAN, SELESAI, DIBATALKAN }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nomor_order", unique = true, nullable = false)
    private String nomorOrder;

    @JsonIgnoreProperties({"servisOrders", "pelanggan", "hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "motor_id", nullable = false)
    private Motor motor;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mekanik_id")
    private Mekanik mekanik;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Column(name = "keluhan", columnDefinition = "TEXT")
    private String keluhan;

    @Column(name = "diagnosa", columnDefinition = "TEXT")
    private String diagnosa;

    @Column(name = "tanggal_masuk")
    private LocalDateTime tanggalMasuk;

    @Column(name = "tanggal_selesai")
    private LocalDateTime tanggalSelesai;

    @Column(name = "total_biaya", precision = 12, scale = 2)
    private BigDecimal totalBiaya;

    @JsonIgnoreProperties({"servisOrder", "hibernateLazyInitializer", "handler"})
    @OneToMany(mappedBy = "servisOrder", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DetailServis> detailServis;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public ServisOrder() {}

    private ServisOrder(Builder builder) {
        this.nomorOrder = builder.nomorOrder;
        this.motor = builder.motor;
        this.mekanik = builder.mekanik;
        this.status = builder.status;
        this.keluhan = builder.keluhan;
        this.diagnosa = builder.diagnosa;
        this.tanggalMasuk = builder.tanggalMasuk;
        this.tanggalSelesai = builder.tanggalSelesai;
        this.totalBiaya = builder.totalBiaya;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String nomorOrder, keluhan, diagnosa;
        private Motor motor;
        private Mekanik mekanik;
        private Status status;
        private LocalDateTime tanggalMasuk, tanggalSelesai;
        private BigDecimal totalBiaya;

        public Builder nomorOrder(String v) { this.nomorOrder = v; return this; }
        public Builder motor(Motor v) { this.motor = v; return this; }
        public Builder mekanik(Mekanik v) { this.mekanik = v; return this; }
        public Builder status(Status v) { this.status = v; return this; }
        public Builder keluhan(String v) { this.keluhan = v; return this; }
        public Builder diagnosa(String v) { this.diagnosa = v; return this; }
        public Builder tanggalMasuk(LocalDateTime v) { this.tanggalMasuk = v; return this; }
        public Builder tanggalSelesai(LocalDateTime v) { this.tanggalSelesai = v; return this; }
        public Builder totalBiaya(BigDecimal v) { this.totalBiaya = v; return this; }
        public ServisOrder build() { return new ServisOrder(this); }
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) status = Status.MENUNGGU;
        if (tanggalMasuk == null) tanggalMasuk = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() { updatedAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomorOrder() { return nomorOrder; }
    public void setNomorOrder(String nomorOrder) { this.nomorOrder = nomorOrder; }
    public Motor getMotor() { return motor; }
    public void setMotor(Motor motor) { this.motor = motor; }
    public Mekanik getMekanik() { return mekanik; }
    public void setMekanik(Mekanik mekanik) { this.mekanik = mekanik; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public String getKeluhan() { return keluhan; }
    public void setKeluhan(String keluhan) { this.keluhan = keluhan; }
    public String getDiagnosa() { return diagnosa; }
    public void setDiagnosa(String diagnosa) { this.diagnosa = diagnosa; }
    public LocalDateTime getTanggalMasuk() { return tanggalMasuk; }
    public void setTanggalMasuk(LocalDateTime tanggalMasuk) { this.tanggalMasuk = tanggalMasuk; }
    public LocalDateTime getTanggalSelesai() { return tanggalSelesai; }
    public void setTanggalSelesai(LocalDateTime tanggalSelesai) { this.tanggalSelesai = tanggalSelesai; }
    public BigDecimal getTotalBiaya() { return totalBiaya; }
    public void setTotalBiaya(BigDecimal totalBiaya) { this.totalBiaya = totalBiaya; }
    public List<DetailServis> getDetailServis() { return detailServis; }
    public void setDetailServis(List<DetailServis> detailServis) { this.detailServis = detailServis; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}

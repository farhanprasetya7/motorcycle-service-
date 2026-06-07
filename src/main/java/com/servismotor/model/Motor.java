package com.servismotor.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "motor")
public class Motor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Merk motor tidak boleh kosong")
    @Column(nullable = false)
    private String merk;

    @NotBlank(message = "Tipe motor tidak boleh kosong")
    @Column(nullable = false)
    private String tipe;

    @NotBlank(message = "Nomor plat tidak boleh kosong")
    @Column(name = "nomor_plat", nullable = false, unique = true)
    private String nomorPlat;

    @Column(name = "tahun_pembuatan")
    private Integer tahunPembuatan;

    @Column(name = "nomor_rangka")
    private String nomorRangka;

    @Column(name = "nomor_mesin")
    private String nomorMesin;

    @JsonIgnoreProperties({"motors", "hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pelanggan_id", nullable = false)
    private Pelanggan pelanggan;

    @JsonIgnore
    @OneToMany(mappedBy = "motor", cascade = CascadeType.ALL)
    private List<ServisOrder> servisOrders;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Motor() {}

    private Motor(Builder builder) {
        this.merk = builder.merk;
        this.tipe = builder.tipe;
        this.nomorPlat = builder.nomorPlat;
        this.tahunPembuatan = builder.tahunPembuatan;
        this.nomorRangka = builder.nomorRangka;
        this.nomorMesin = builder.nomorMesin;
        this.pelanggan = builder.pelanggan;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String merk, tipe, nomorPlat, nomorRangka, nomorMesin;
        private Integer tahunPembuatan;
        private Pelanggan pelanggan;

        public Builder merk(String merk) { this.merk = merk; return this; }
        public Builder tipe(String tipe) { this.tipe = tipe; return this; }
        public Builder nomorPlat(String nomorPlat) { this.nomorPlat = nomorPlat; return this; }
        public Builder tahunPembuatan(Integer tahunPembuatan) { this.tahunPembuatan = tahunPembuatan; return this; }
        public Builder nomorRangka(String nomorRangka) { this.nomorRangka = nomorRangka; return this; }
        public Builder nomorMesin(String nomorMesin) { this.nomorMesin = nomorMesin; return this; }
        public Builder pelanggan(Pelanggan pelanggan) { this.pelanggan = pelanggan; return this; }
        public Motor build() { return new Motor(this); }
    }

    @PrePersist
    protected void onCreate() { createdAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMerk() { return merk; }
    public void setMerk(String merk) { this.merk = merk; }
    public String getTipe() { return tipe; }
    public void setTipe(String tipe) { this.tipe = tipe; }
    public String getNomorPlat() { return nomorPlat; }
    public void setNomorPlat(String nomorPlat) { this.nomorPlat = nomorPlat; }
    public Integer getTahunPembuatan() { return tahunPembuatan; }
    public void setTahunPembuatan(Integer tahunPembuatan) { this.tahunPembuatan = tahunPembuatan; }
    public String getNomorRangka() { return nomorRangka; }
    public void setNomorRangka(String nomorRangka) { this.nomorRangka = nomorRangka; }
    public String getNomorMesin() { return nomorMesin; }
    public void setNomorMesin(String nomorMesin) { this.nomorMesin = nomorMesin; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public void setPelanggan(Pelanggan pelanggan) { this.pelanggan = pelanggan; }
    public List<ServisOrder> getServisOrders() { return servisOrders; }
    public void setServisOrders(List<ServisOrder> servisOrders) { this.servisOrders = servisOrders; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

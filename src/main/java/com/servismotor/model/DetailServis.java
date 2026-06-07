package com.servismotor.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "detail_servis")
public class DetailServis {

    public enum TipeItem { JASA, SPAREPART }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "servis_order_id", nullable = false)
    private ServisOrder servisOrder;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipe_item", nullable = false)
    private TipeItem tipeItem;

    @Column(name = "nama_item", nullable = false)
    private String namaItem;

    @Column(nullable = false)
    private Integer jumlah;

    @Column(name = "harga_satuan", precision = 12, scale = 2, nullable = false)
    private BigDecimal hargaSatuan;

    @Column(name = "subtotal", precision = 12, scale = 2)
    private BigDecimal subtotal;

    public DetailServis() {}

    private DetailServis(Builder builder) {
        this.servisOrder = builder.servisOrder;
        this.tipeItem = builder.tipeItem;
        this.namaItem = builder.namaItem;
        this.jumlah = builder.jumlah;
        this.hargaSatuan = builder.hargaSatuan;
        this.subtotal = builder.subtotal;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private ServisOrder servisOrder;
        private TipeItem tipeItem;
        private String namaItem;
        private Integer jumlah;
        private BigDecimal hargaSatuan, subtotal;

        public Builder servisOrder(ServisOrder servisOrder) { this.servisOrder = servisOrder; return this; }
        public Builder tipeItem(TipeItem tipeItem) { this.tipeItem = tipeItem; return this; }
        public Builder namaItem(String namaItem) { this.namaItem = namaItem; return this; }
        public Builder jumlah(Integer jumlah) { this.jumlah = jumlah; return this; }
        public Builder hargaSatuan(BigDecimal hargaSatuan) { this.hargaSatuan = hargaSatuan; return this; }
        public Builder subtotal(BigDecimal subtotal) { this.subtotal = subtotal; return this; }
        public DetailServis build() { return new DetailServis(this); }
    }

    @PrePersist
    @PreUpdate
    public void calculateSubtotal() {
        if (hargaSatuan != null && jumlah != null) {
            subtotal = hargaSatuan.multiply(BigDecimal.valueOf(jumlah));
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ServisOrder getServisOrder() { return servisOrder; }
    public void setServisOrder(ServisOrder servisOrder) { this.servisOrder = servisOrder; }
    public TipeItem getTipeItem() { return tipeItem; }
    public void setTipeItem(TipeItem tipeItem) { this.tipeItem = tipeItem; }
    public String getNamaItem() { return namaItem; }
    public void setNamaItem(String namaItem) { this.namaItem = namaItem; }
    public Integer getJumlah() { return jumlah; }
    public void setJumlah(Integer jumlah) { this.jumlah = jumlah; }
    public BigDecimal getHargaSatuan() { return hargaSatuan; }
    public void setHargaSatuan(BigDecimal hargaSatuan) { this.hargaSatuan = hargaSatuan; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
}

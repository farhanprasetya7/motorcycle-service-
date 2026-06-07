package com.servismotor.dto;

import com.servismotor.model.DetailServis;
import java.math.BigDecimal;

public class DetailServisRequest {
    private DetailServis.TipeItem tipeItem;
    private String namaItem;
    private Integer jumlah;
    private BigDecimal hargaSatuan;

    public DetailServisRequest() {}
    public DetailServis.TipeItem getTipeItem() { return tipeItem; }
    public void setTipeItem(DetailServis.TipeItem tipeItem) { this.tipeItem = tipeItem; }
    public String getNamaItem() { return namaItem; }
    public void setNamaItem(String namaItem) { this.namaItem = namaItem; }
    public Integer getJumlah() { return jumlah; }
    public void setJumlah(Integer jumlah) { this.jumlah = jumlah; }
    public BigDecimal getHargaSatuan() { return hargaSatuan; }
    public void setHargaSatuan(BigDecimal hargaSatuan) { this.hargaSatuan = hargaSatuan; }
}

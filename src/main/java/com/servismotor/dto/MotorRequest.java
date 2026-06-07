package com.servismotor.dto;

public class MotorRequest {
    private String merk;
    private String tipe;
    private String nomorPlat;
    private Integer tahunPembuatan;
    private String nomorRangka;
    private String nomorMesin;
    private Long pelangganId;

    public MotorRequest() {}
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
    public Long getPelangganId() { return pelangganId; }
    public void setPelangganId(Long pelangganId) { this.pelangganId = pelangganId; }
}

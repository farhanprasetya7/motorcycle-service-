package com.servismotor.dto;

public class PelangganRequest {
    private String nama;
    private String noTelepon;
    private String alamat;

    public PelangganRequest() {}
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getNoTelepon() { return noTelepon; }
    public void setNoTelepon(String noTelepon) { this.noTelepon = noTelepon; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
}

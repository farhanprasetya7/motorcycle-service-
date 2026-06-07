package com.servismotor.dto;

import java.util.List;

public class ServisOrderRequest {
    private Long motorId;
    private Long mekanikId;
    private String keluhan;
    private List<DetailServisRequest> detailServis;

    public ServisOrderRequest() {}
    public Long getMotorId() { return motorId; }
    public void setMotorId(Long motorId) { this.motorId = motorId; }
    public Long getMekanikId() { return mekanikId; }
    public void setMekanikId(Long mekanikId) { this.mekanikId = mekanikId; }
    public String getKeluhan() { return keluhan; }
    public void setKeluhan(String keluhan) { this.keluhan = keluhan; }
    public List<DetailServisRequest> getDetailServis() { return detailServis; }
    public void setDetailServis(List<DetailServisRequest> detailServis) { this.detailServis = detailServis; }
}

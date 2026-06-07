package com.servismotor.dto;

public class UpdateStatusRequest {
    private String status;
    private String diagnosa;

    public UpdateStatusRequest() {}
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDiagnosa() { return diagnosa; }
    public void setDiagnosa(String diagnosa) { this.diagnosa = diagnosa; }
}

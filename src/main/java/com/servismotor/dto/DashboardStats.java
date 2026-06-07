package com.servismotor.dto;

import java.math.BigDecimal;

public class DashboardStats {
    private long totalPelanggan;
    private long totalMotor;
    private long orderMenunggu;
    private long orderDikerjakan;
    private long orderSelesai;
    private BigDecimal pendapatanBulanIni;

    public DashboardStats() {}

    private DashboardStats(Builder builder) {
        this.totalPelanggan = builder.totalPelanggan;
        this.totalMotor = builder.totalMotor;
        this.orderMenunggu = builder.orderMenunggu;
        this.orderDikerjakan = builder.orderDikerjakan;
        this.orderSelesai = builder.orderSelesai;
        this.pendapatanBulanIni = builder.pendapatanBulanIni;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private long totalPelanggan;
        private long totalMotor;
        private long orderMenunggu;
        private long orderDikerjakan;
        private long orderSelesai;
        private BigDecimal pendapatanBulanIni;

        public Builder totalPelanggan(long v) { this.totalPelanggan = v; return this; }
        public Builder totalMotor(long v) { this.totalMotor = v; return this; }
        public Builder orderMenunggu(long v) { this.orderMenunggu = v; return this; }
        public Builder orderDikerjakan(long v) { this.orderDikerjakan = v; return this; }
        public Builder orderSelesai(long v) { this.orderSelesai = v; return this; }
        public Builder pendapatanBulanIni(BigDecimal v) { this.pendapatanBulanIni = v; return this; }
        public DashboardStats build() { return new DashboardStats(this); }
    }

    public long getTotalPelanggan() { return totalPelanggan; }
    public void setTotalPelanggan(long totalPelanggan) { this.totalPelanggan = totalPelanggan; }
    public long getTotalMotor() { return totalMotor; }
    public void setTotalMotor(long totalMotor) { this.totalMotor = totalMotor; }
    public long getOrderMenunggu() { return orderMenunggu; }
    public void setOrderMenunggu(long orderMenunggu) { this.orderMenunggu = orderMenunggu; }
    public long getOrderDikerjakan() { return orderDikerjakan; }
    public void setOrderDikerjakan(long orderDikerjakan) { this.orderDikerjakan = orderDikerjakan; }
    public long getOrderSelesai() { return orderSelesai; }
    public void setOrderSelesai(long orderSelesai) { this.orderSelesai = orderSelesai; }
    public BigDecimal getPendapatanBulanIni() { return pendapatanBulanIni; }
    public void setPendapatanBulanIni(BigDecimal pendapatanBulanIni) { this.pendapatanBulanIni = pendapatanBulanIni; }
}

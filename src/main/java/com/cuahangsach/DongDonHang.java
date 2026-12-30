package com.cuahangsach;

import jakarta.persistence.Embeddable;

@Embeddable
public class DongDonHang {

    private String tenSach;
    private long gia;
    private int soLuong;

    protected DongDonHang() {
    }

    public DongDonHang(String tenSach, long gia, int soLuong) {
        this.tenSach = tenSach;
        this.gia = gia;
        this.soLuong = soLuong;
    }

    public String getTenSach() { return tenSach; }
    public long getGia() { return gia; }
    public int getSoLuong() { return soLuong; }
    public long getThanhTien() { return gia * soLuong; }
}
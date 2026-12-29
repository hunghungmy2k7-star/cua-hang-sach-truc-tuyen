package com.cuahangsach;

public record DongGioHang(Sach sach, int soLuong) {

    public long thanhTien() {
        return sach.getGia() * soLuong;
    }
}
package com.cuahangsach;

public enum TrangThai {
    MOI("Mới"),
    DANG_GIAO("Đang giao"),
    DA_GIAO("Đã giao");

    private final String ten;

    TrangThai(String ten) {
        this.ten = ten;
    }

    public String getTen() {
        return ten;
    }
}
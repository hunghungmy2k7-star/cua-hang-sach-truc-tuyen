package com.cuahangsach;

public record SachBanChay(String tenSach, int soLuong, long tien) {

    public SachBanChay cong(SachBanChay khac) {
        return new SachBanChay(tenSach, soLuong + khac.soLuong, tien + khac.tien);
    }
}
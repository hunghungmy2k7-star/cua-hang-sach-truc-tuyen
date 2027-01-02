package com.cuahangsach;

public enum TheLoai {
    VAN_HOC("Văn học"),
    THIEU_NHI("Thiếu nhi"),
    KINH_TE("Kinh tế"),
    KY_NANG("Kỹ năng"),
    KHAC("Khác");

    private final String ten;

    TheLoai(String ten) {
        this.ten = ten;
    }

    public String getTen() {
        return ten;
    }
}
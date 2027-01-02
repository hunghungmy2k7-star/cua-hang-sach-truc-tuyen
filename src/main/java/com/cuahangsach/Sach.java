package com.cuahangsach;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class Sach {
    @Id
    @GeneratedValue
    private Long id;

    private String ten;
    private String tacGia;
    private long gia;
    private String anhBia;
    private Integer tonKho = 0;
    
    @Enumerated(EnumType.STRING)
    private TheLoai theLoai = TheLoai.KHAC;

    protected Sach() {
    }

    public Sach(String ten, String tacGia, long gia) {
        this.ten = ten;
        this.tacGia = tacGia;
        this.gia = gia;
    }
        public void capNhat(String ten, String tacGia, long gia) {
        this.ten = ten;
        this.tacGia = tacGia;
        this.gia = gia;
    }

    public String getAnhBia() {
        return anhBia;
    }

    public void setAnhBia(String anhBia) {
        this.anhBia = anhBia;
    }
    public int getTonKho() {
        return tonKho == null ? 0 : tonKho;
    }
        public TheLoai getTheLoai() {
        return theLoai == null ? TheLoai.KHAC : theLoai;
    }

    public void setTheLoai(TheLoai theLoai) {
        this.theLoai = theLoai;
    }

    public Long getId() {
        return id;
    }
    public String getTen() {
        return ten;
    }

    public String getTacGia() {
        return tacGia;
    }

    public long getGia() {
        return gia;
    }

}

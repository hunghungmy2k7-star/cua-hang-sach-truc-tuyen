package com.cuahangsach;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Sach {
    @Id
    @GeneratedValue
    private Long id;

    private String ten;
    private String tacGia;
    private long gia;
    private String anhBia;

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

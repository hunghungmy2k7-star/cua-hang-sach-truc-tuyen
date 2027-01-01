package com.cuahangsach;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class DonHang {

    @Id
    @GeneratedValue
    private Long id;

    private String hoTen;
    private String soDienThoai;
    private String diaChi;
    private LocalDateTime thoiGianDat = LocalDateTime.now();
    
    @Enumerated(EnumType.STRING)
    private TrangThai trangThai = TrangThai.MOI;

    @ElementCollection
    private List<DongDonHang> cacDong = new ArrayList<>();

    protected DonHang() {
    }

    public DonHang(String hoTen, String soDienThoai, String diaChi) {
        this.hoTen = hoTen;
        this.soDienThoai = soDienThoai;
        this.diaChi = diaChi;
    }

    public void themDong(Sach sach, int soLuong) {
        cacDong.add(new DongDonHang(sach.getTen(), sach.getGia(), soLuong));
    }

    public long getTongTien() {
        long tong = 0;
        for (DongDonHang dong : cacDong) {
            tong += dong.getThanhTien();
        }
        return tong;
    }
        public TrangThai getTrangThai() {
        return trangThai == null ? TrangThai.MOI : trangThai;
    }

    public void setTrangThai(TrangThai trangThai) {
        this.trangThai = trangThai;
    }

    public Long getId() { return id; }
    public String getHoTen() { return hoTen; }
    public String getSoDienThoai() { return soDienThoai; }
    public String getDiaChi() { return diaChi; }
    public LocalDateTime getThoiGianDat() { return thoiGianDat; }
    public List<DongDonHang> getCacDong() { return cacDong; }
}
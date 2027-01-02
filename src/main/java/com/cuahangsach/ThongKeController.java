package com.cuahangsach;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ThongKeController {

    private final DonHangRepository donHangRepository;

    public ThongKeController(DonHangRepository donHangRepository) {
        this.donHangRepository = donHangRepository;
    }

    @GetMapping("/quan-ly/thong-ke")
    public String xem(Model model) {
        List<DonHang> cacDon = donHangRepository.findAll();
        long doanhThu = 0;
        long chuaGiaoXong = 0;
        Map<String, SachBanChay> theoTen = new HashMap<>();
        for (DonHang don : cacDon) {
            if (don.getTrangThai() == TrangThai.DA_GIAO) {
                doanhThu += don.getTongTien();
            } else {
                chuaGiaoXong += don.getTongTien();
            }
            for (DongDonHang dong : don.getCacDong()) {
                SachBanChay sach = new SachBanChay(dong.getTenSach(), dong.getSoLuong(), dong.getThanhTien());
                theoTen.merge(dong.getTenSach(), sach, SachBanChay::cong);
            }
        }
        List<SachBanChay> banChay = theoTen.values().stream()
                .sorted(Comparator.comparingInt(SachBanChay::soLuong).reversed())
                .limit(5)
                .toList();
        model.addAttribute("soDon", cacDon.size());
        model.addAttribute("doanhThu", doanhThu);
        model.addAttribute("chuaGiaoXong", chuaGiaoXong);
        model.addAttribute("banChay", banChay);
        return "thong-ke";
    }
}
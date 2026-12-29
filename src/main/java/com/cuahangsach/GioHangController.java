package com.cuahangsach;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class GioHangController {

    private final GioHang gioHang;
    private final SachRepository sachRepository;

    public GioHangController(GioHang gioHang, SachRepository sachRepository) {
        this.gioHang = gioHang;
        this.sachRepository = sachRepository;
    }

    @PostMapping("/gio-hang/them/{id}")
    public String them(@PathVariable("id") Long id) {
        if (sachRepository.existsById(id)) {
            gioHang.them(id);
        }
        return "redirect:/gio-hang";
    }
        @PostMapping("/gio-hang/xoa/{id}")
    public String xoa(@PathVariable("id") Long id) {
        gioHang.xoa(id);
        return "redirect:/gio-hang";
    }

    @GetMapping("/gio-hang")
    public String xem(Model model) {
        List<DongGioHang> cacDong = new ArrayList<>();
        long tongTien = 0;
        for (Sach sach : sachRepository.findAllById(gioHang.getSoLuongTheoMa().keySet())) {
            DongGioHang dong = new DongGioHang(sach, gioHang.getSoLuongTheoMa().get(sach.getId()));
            cacDong.add(dong);
            tongTien += dong.thanhTien();
        }
        model.addAttribute("cacDong", cacDong);
        model.addAttribute("tongTien", tongTien);
        return "gio-hang";
    }
}
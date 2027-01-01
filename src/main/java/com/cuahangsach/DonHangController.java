package com.cuahangsach;

import java.security.Principal;
import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DonHangController {

    private final GioHang gioHang;
    private final SachRepository sachRepository;
    private final DonHangRepository donHangRepository;

    public DonHangController(GioHang gioHang, SachRepository sachRepository, DonHangRepository donHangRepository) {
        this.gioHang = gioHang;
        this.sachRepository = sachRepository;
        this.donHangRepository = donHangRepository;
    }

    @GetMapping("/dat-hang")
    public String form() {
        if (gioHang.getSoLuongTheoMa().isEmpty()) {
            return "redirect:/gio-hang";
        }
        return "dat-hang";
    }

    @Transactional
    @PostMapping("/dat-hang")
    public String datHang(@RequestParam("hoTen") String hoTen,
                          @RequestParam("soDienThoai") String soDienThoai,
                          @RequestParam("diaChi") String diaChi,
                          HttpSession phien, RedirectAttributes thongBao) {
        if (gioHang.getSoLuongTheoMa().isEmpty()) {
            return "redirect:/gio-hang";
        }
        DonHang donHang = new DonHang(hoTen, soDienThoai, diaChi);
        for (Sach sach : sachRepository.findAllById(gioHang.getSoLuongTheoMa().keySet())) {
            int soLuong = gioHang.getSoLuongTheoMa().get(sach.getId());
            if (sachRepository.doiTonKho(sach.getId(), -soLuong) == 0) {
                TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
                thongBao.addFlashAttribute("loi", "Sách \"" + sach.getTen() + "\" chỉ còn " + sach.getTonKho() + " cuốn.");
                return "redirect:/gio-hang";
            }
            donHang.themDong(sach, soLuong);
        }
        donHangRepository.save(donHang);
        gioHang.xoaHet();
        phien.setAttribute("donVuaDat", donHang.getId());
        return "redirect:/don-hang/" + donHang.getId();
    }

    @GetMapping("/don-hang/{id}")
    public String xem(@PathVariable("id") Long id, Model model, HttpSession phien, Principal nguoiQuanLy) {
        if (nguoiQuanLy == null && !id.equals(phien.getAttribute("donVuaDat"))) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        DonHang donHang = donHangRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        model.addAttribute("donHang", donHang);
        return "don-hang";
    }
}
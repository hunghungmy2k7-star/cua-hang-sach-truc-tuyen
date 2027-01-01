package com.cuahangsach;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class QuanLyController {

    private final DonHangRepository donHangRepository;

    public QuanLyController(DonHangRepository donHangRepository) {
        this.donHangRepository = donHangRepository;
    }

    @GetMapping("/quan-ly")
    public String danhSach(Model model) {
        model.addAttribute("danhSach", donHangRepository.findAll(Sort.by("id").descending()));
        model.addAttribute("cacTrangThai", TrangThai.values());
        return "quan-ly";
    }

    @PostMapping("/quan-ly/don-hang/{id}/trang-thai")
    public String doiTrangThai(@PathVariable("id") Long id,
                               @RequestParam("trangThai") TrangThai trangThai) {
        DonHang donHang = donHangRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        donHang.setTrangThai(trangThai);
        donHangRepository.save(donHang);
        return "redirect:/quan-ly";
    }
}
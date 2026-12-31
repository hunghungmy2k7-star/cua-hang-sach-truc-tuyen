package com.cuahangsach;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class QuanLyController {

    private final DonHangRepository donHangRepository;

    public QuanLyController(DonHangRepository donHangRepository) {
        this.donHangRepository = donHangRepository;
    }

    @GetMapping("/quan-ly")
    public String danhSach(Model model) {
        model.addAttribute("danhSach", donHangRepository.findAll(Sort.by("id").descending()));
        return "quan-ly";
    }
}
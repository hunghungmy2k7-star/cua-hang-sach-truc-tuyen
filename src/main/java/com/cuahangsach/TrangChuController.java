package com.cuahangsach;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TrangChuController {

    private final SachRepository sachRepository;

    public TrangChuController(SachRepository sachRepository) {
        this.sachRepository = sachRepository;
    }

    @GetMapping("/")
    public String trangChu(Model model) {
        model.addAttribute("sachNoiBat", sachRepository.findTop4ByTonKhoGreaterThanOrderByIdDesc(0));
        return "trang-chu";
    }
}
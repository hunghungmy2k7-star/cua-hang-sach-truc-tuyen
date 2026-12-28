package com.cuahangsach;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SachController {

    private final SachRepository sachRepository;

    public SachController(SachRepository sachRepository) {
        this.sachRepository = sachRepository;
    }

    @GetMapping("/sach")
    public String danhSach(Model model) {
        model.addAttribute("danhSach", sachRepository.findAll());
        return "sach";
    }
}
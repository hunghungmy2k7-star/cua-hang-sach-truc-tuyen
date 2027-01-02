package com.cuahangsach;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class SachController {

    private final SachRepository sachRepository;

    public SachController(SachRepository sachRepository) {
        this.sachRepository = sachRepository;
    }

    @GetMapping("/sach")
    public String danhSach(@RequestParam(name = "tuKhoa", defaultValue = "") String tuKhoa,
                           @RequestParam(name = "theLoai", required = false) TheLoai theLoai, Model model) {
        model.addAttribute("danhSach", sachRepository.findByTenContainingIgnoreCase(tuKhoa.trim()).stream()
                .filter(sach -> theLoai == null || sach.getTheLoai() == theLoai)
                .toList());
        model.addAttribute("cacTheLoai", TheLoai.values());
        model.addAttribute("theLoaiDangChon", theLoai);
        model.addAttribute("tuKhoa", tuKhoa);
        return "sach";
    }

    @GetMapping("/sach/{id}")
    public String chiTiet(@PathVariable("id") Long id, Model model) {
        Sach sach = sachRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        model.addAttribute("sach", sach);
        return "chi-tiet";
    }
}
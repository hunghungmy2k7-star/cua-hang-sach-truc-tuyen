package com.cuahangsach;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class QuanLySachController {

    private final SachRepository sachRepository;

    public QuanLySachController(SachRepository sachRepository) {
        this.sachRepository = sachRepository;
    }

    @ModelAttribute("cacTheLoai")
    public TheLoai[] cacTheLoai() {
        return TheLoai.values();
    }

    @GetMapping("/quan-ly/sach")
    public String danhSach(Model model) {
        model.addAttribute("danhSach", sachRepository.findAll(Sort.by("id")));
        return "quan-ly-sach";
    }

    @PostMapping("/quan-ly/sach/xoa/{id}")
    public String xoa(@PathVariable("id") Long id) {
        sachRepository.deleteById(id);
        return "redirect:/quan-ly/sach";
    }

    @GetMapping("/quan-ly/sach/them")
    public String formThem() {
        return "them-sach";
    }

    @PostMapping("/quan-ly/sach/them")
    public String them(@RequestParam("ten") String ten,
                       @RequestParam("tacGia") String tacGia,
                       @RequestParam("gia") long gia,
                       @RequestParam("theLoai") TheLoai theLoai) {
        Sach sach = new Sach(ten, tacGia, gia);
        sach.setTheLoai(theLoai);
        sachRepository.save(sach);
        return "redirect:/quan-ly/sach";
    }

    @GetMapping("/quan-ly/sach/sua/{id}")
    public String formSua(@PathVariable("id") Long id, Model model) {
        model.addAttribute("sach", timSach(id));
        return "sua-sach";
    }

    @PostMapping("/quan-ly/sach/sua/{id}")
    public String sua(@PathVariable("id") Long id,
                      @RequestParam("ten") String ten,
                      @RequestParam("tacGia") String tacGia,
                      @RequestParam("gia") long gia,
                      @RequestParam("theLoai") TheLoai theLoai) {
        Sach sach = timSach(id);
        sach.capNhat(ten, tacGia, gia);
        sach.setTheLoai(theLoai);
        sachRepository.save(sach);
        return "redirect:/quan-ly/sach";
    }

    @PostMapping("/quan-ly/sach/ton-kho/{id}")
    public String doiTonKho(@PathVariable("id") Long id, @RequestParam("thayDoi") int thayDoi) {
        sachRepository.doiTonKho(id, thayDoi);
        return "redirect:/quan-ly/sach";
    }

    private Sach timSach(Long id) {
        return sachRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
package com.cuahangsach;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class AnhBiaController {

    private static final Path THU_MUC = Path.of("data", "anh-bia").toAbsolutePath();

    private final SachRepository sachRepository;

    public AnhBiaController(SachRepository sachRepository) {
        this.sachRepository = sachRepository;
    }

    @GetMapping("/quan-ly/sach/anh/{id}")
    public String form(@PathVariable("id") Long id, Model model) {
        model.addAttribute("sach", timSach(id));
        return "anh-bia";
    }

    @PostMapping("/quan-ly/sach/anh/{id}")
    public String luu(@PathVariable("id") Long id, @RequestParam("anh") MultipartFile anh) throws IOException {
        Sach sach = timSach(id);
        String duoi = switch (String.valueOf(anh.getContentType())) {
            case "image/jpeg" -> ".jpg";
            case "image/png" -> ".png";
            case "image/webp" -> ".webp";
            default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        };
        Files.createDirectories(THU_MUC);
        anh.transferTo(THU_MUC.resolve(id + duoi));
        sach.setAnhBia(id + duoi);
        sachRepository.save(sach);
        return "redirect:/quan-ly/sach";
    }

    private Sach timSach(Long id) {
        return sachRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
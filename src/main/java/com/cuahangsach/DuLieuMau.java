package com.cuahangsach;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DuLieuMau implements CommandLineRunner {

    private final SachRepository sachRepository;

    public DuLieuMau(SachRepository sachRepository) {
        this.sachRepository = sachRepository;
    }

    @Override
    public void run(String... args) {
        if (sachRepository.count() == 0) {
            sachRepository.saveAll(List.of(
                new Sach("Dế Mèn phiêu lưu ký", "Tô Hoài", 65000),
                new Sach("Số đỏ", "Vũ Trọng Phụng", 80000),
                new Sach("Tắt đèn", "Ngô Tất Tố", 55000),
                new Sach("Truyện Kiều", "Nguyễn Du", 90000)
            ));
        }
        System.out.println("So sach trong kho: " + sachRepository.count());
    }
}
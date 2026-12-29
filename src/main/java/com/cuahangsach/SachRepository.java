package com.cuahangsach;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SachRepository extends JpaRepository<Sach, Long> {

    List<Sach> findByTenContainingIgnoreCase(String tuKhoa);
}
package com.cuahangsach;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface SachRepository extends JpaRepository<Sach, Long> {

    List<Sach> findByTenContainingIgnoreCase(String tuKhoa);
    
    List<Sach> findTop4ByTonKhoGreaterThanOrderByIdDesc(int soLuong);
    @Transactional
    @Modifying
    @Query("update Sach s set s.tonKho = coalesce(s.tonKho, 0) + :thayDoi "
            + "where s.id = :id and coalesce(s.tonKho, 0) + :thayDoi >= 0")
    int doiTonKho(@Param("id") Long id, @Param("thayDoi") int thayDoi);
}
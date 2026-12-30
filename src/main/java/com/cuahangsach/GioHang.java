package com.cuahangsach;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class GioHang {

    private final Map<Long, Integer> soLuongTheoMa = new LinkedHashMap<>();

    public void them(Long maSach) {
        soLuongTheoMa.merge(maSach, 1, Integer::sum);
    }
        public void xoa(Long maSach) {
        soLuongTheoMa.remove(maSach);
    }
        public void xoaHet() {
        soLuongTheoMa.clear();
    }

    public Map<Long, Integer> getSoLuongTheoMa() {
        return soLuongTheoMa;
    }
}
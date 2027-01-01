package com.cuahangsach;

import java.security.Principal;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class ThongTinMenu {

    @ModelAttribute("daDangNhap")
    public boolean daDangNhap(Principal nguoiQuanLy) {
        return nguoiQuanLy != null;
    }
}
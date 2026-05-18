package com.example.ex4ss3.controller;

import com.example.ex4ss3.model.SinhVien;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SinhVienController {
    @GetMapping(
            value = "/sinhvien",
            produces = {
                    "application/json",
                    "application/xml"
            }
    )
    public List<SinhVien> getDanhSachSinhVien() {
        List<SinhVien> ds = new ArrayList<>();
        ds.add(new SinhVien("SV001", "Nguyen Van A", 9));
        ds.add(new SinhVien("SV002", "Tran Thi B", 8));
        ds.add(new SinhVien("SV003", "Le Van C", 7));
        return ds;
    }
}

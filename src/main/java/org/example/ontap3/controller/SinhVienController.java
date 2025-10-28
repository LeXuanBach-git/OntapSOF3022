package org.example.ontap3.controller;

import org.example.ontap3.service.LopHocService;
import org.example.ontap3.service.SinhVienService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/sinh-vien")
public class SinhVienController {
    @Autowired
    private SinhVienService sinhVienService;

    @Autowired
    private LopHocService lopHocService;

    @GetMapping("hien-thi")
    public String sinhVien(Model model) {
        model.addAttribute("sinhViens", sinhVienService.getSinhViens());
        return "sinh-vien";
    }
}

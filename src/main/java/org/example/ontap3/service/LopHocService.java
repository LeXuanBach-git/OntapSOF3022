package org.example.ontap3.service;

import org.example.ontap3.model.LopHoc;
import org.example.ontap3.model.SinhVien;
import org.example.ontap3.repository.LopHocRepository;
import org.example.ontap3.repository.SinhVienRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LopHocService {
    LopHocRepository lopHocRepository;
    public List<LopHoc> getLopHocs() {
        return lopHocRepository.findAll();
    }

    public void saveLopHoc(LopHoc lopHoc) {
        lopHocRepository.save(lopHoc);
    }

    public LopHoc getLopHocById(Integer id) {
        return lopHocRepository.findById(id).orElse(null);
    }

    public void deleteLopHocById(Integer id) {
        lopHocRepository.deleteById(id);
    }

    public void updateLopHoc(LopHoc lopHoc) {
        lopHocRepository.save(lopHoc);
    }
}

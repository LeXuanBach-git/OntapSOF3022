package org.example.ontap3.service;

import org.example.ontap3.model.SinhVien;
import org.example.ontap3.repository.SinhVienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SinhVienService {
    @Autowired
    SinhVienRepository sinhVienRepository;
    public List<SinhVien> getSinhViens() {
        return sinhVienRepository.findAll();
    }

    public void saveSinhVien(SinhVien sinhVien) {
        sinhVienRepository.save(sinhVien);
    }

    public SinhVien getSinhVienById(Integer id) {
        return sinhVienRepository.findById(id).get();
    }

    public void deleteSinhVienById(Integer id) {
        sinhVienRepository.deleteById(id);
    }

    public void updateSinhVien(SinhVien sinhVien) {
        sinhVienRepository.save(sinhVien);
    }

}

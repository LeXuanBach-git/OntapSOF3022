package org.example.ontap3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sinh_vien")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SinhVien {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String ten;
    private String diaChi;

    @ManyToOne
    @JoinColumn(name = "id_lop_hoc", referencedColumnName = "id")
    private LopHoc lopHoc;
}

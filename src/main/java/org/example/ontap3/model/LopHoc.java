package org.example.ontap3.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "lop_hoc")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LopHoc {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String tenLopHoc;
    private String phongHoc;

//    @OneToMany(fetch = FetchType.LAZY, mappedBy = "phongBan", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<LopHoc> lopHocs;

}

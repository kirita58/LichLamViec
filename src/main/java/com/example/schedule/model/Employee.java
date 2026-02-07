package com.example.schedule.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "nhan_vien")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_quyen_han", nullable = false)
    private Role role;

    @Column(name = "ma_nhan_vien", insertable = false, updatable = false)
    private String employeeCode;

    @Column(name = "ten_nhan_vien", nullable = false, length = 255)
    private String fullName;

    @Column(name = "ten_tai_khoan", nullable = false, length = 255)
    private String username;

    @Column(name = "mat_khau", nullable = false, length = 255)
    private String password;

    @Column(name = "email", length = 255)
    private String email;

    @Column(name = "so_dien_thoai", length = 12)
    private String phone;

    @Column(name = "anh_nhan_vien", length = 255)
    private String image;

    @Column(name = "ngay_sinh")
    private LocalDate birthday;

    @Column(name = "ghi_chu", length = 255)
    private String note;

    @Column(name = "thanh_pho", length = 255)
    private String city;

    @Column(name = "quan", length = 255)
    private String district;

    @Column(name = "phuong", length = 255)
    private String ward;

    @Column(name = "dia_chi_cu_the", length = 255)
    private String address;

    @Builder.Default
    @Column(name = "trang_thai", nullable = false)
    private Boolean status = true;

    @Builder.Default
    @Column(name = "xoa_mem", nullable = false)
    private Boolean isDeleted = false;

    @Builder.Default
    @Column(name = "ngay_tao", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "nguoi_tao")
    private Integer createdBy;

    @Column(name = "ngay_cap_nhat")
    private LocalDateTime updatedAt;

    @Column(name = "nguoi_cap_nhat")
    private Integer updatedBy;
}

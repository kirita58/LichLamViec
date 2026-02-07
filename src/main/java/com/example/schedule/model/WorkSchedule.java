package com.example.schedule.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "lich_lam_viec", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"id_nhan_vien", "ngay_lam", "id_ca_lam"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nhan_vien", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ca_lam", nullable = false)
    private Shift shift;

    @Column(name = "ngay_lam", nullable = false)
    private LocalDate workingDate;

    @Column(name = "ghi_chu", length = 255)
    private String note;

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
}

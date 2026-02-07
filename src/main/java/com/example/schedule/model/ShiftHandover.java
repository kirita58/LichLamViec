package com.example.schedule.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "giao_ca")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShiftHandover {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_giao_ca", insertable = false, updatable = false)
    private String handoverCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nhan_vien", nullable = false)
    private Employee employee;

    @Builder.Default
    @Column(name = "thoi_gian_nhan_ca", nullable = false)
    private LocalDateTime startTime = LocalDateTime.now();

    @Column(name = "thoi_gian_ket_ca")
    private LocalDateTime endTime;

    @Builder.Default
    @Column(name = "tien_ban_dau", nullable = false, precision = 18, scale = 2)
    private BigDecimal initialAmount = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "tong_tien_trong_ca", precision = 18, scale = 2)
    private BigDecimal totalAmount = BigDecimal.ZERO;

    @Column(name = "tien_mat_thuc_te", precision = 18, scale = 2)
    private BigDecimal actualCash;

    @Column(name = "ghi_chu", length = 255)
    private String note;

    @Builder.Default
    @Column(name = "trang_thai", nullable = false)
    private Integer status = 0;

    @Builder.Default
    @Column(name = "xoa_mem", nullable = false)
    private Boolean isDeleted = false;
}

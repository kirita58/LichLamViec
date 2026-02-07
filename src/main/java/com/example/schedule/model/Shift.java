package com.example.schedule.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalTime;

@Entity
@Table(name = "ca_lam")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shift {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_ca", insertable = false, updatable = false)
    private String shiftCode;

    @Column(name = "ten_ca", nullable = false, length = 100)
    private String name;

    @Column(name = "gio_bat_dau", nullable = false)
    private LocalTime startTime;

    @Column(name = "gio_ket_thuc", nullable = false)
    private LocalTime endTime;

    @Column(name = "mo_ta", length = 255)
    private String description;

    @Builder.Default
    @Column(name = "trang_thai", nullable = false)
    private Boolean status = true;

    @Builder.Default
    @Column(name = "xoa_mem", nullable = false)
    private Boolean isDeleted = false;
}

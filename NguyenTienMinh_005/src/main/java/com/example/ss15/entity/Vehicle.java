package com.example.ss15.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Biển số xe không được để trống")
    @Size(min = 5, max = 20, message = "Biển số xe phải từ 5 đến 20 ký tự")
    @Column(nullable = false, unique = true, length = 20)
    private String licensePlate;

    @NotBlank(message = "Tên tài xế không được để trống")
    @Column(nullable = false)
    private String driverName;

    @NotNull(message = "Năm sản xuất không được để trống")
    @Min(value = 1990, message = "Năm sản xuất phải từ 1990 trở lên")
    private Integer manufactureYear;

    @NotNull(message = "Ngày đăng ký dịch vụ không được để trống")
    @PastOrPresent(message = "Ngày đăng ký không được là ngày trong tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate joinDate;

    private String vehicleImage;

    private Boolean isActive = true;

    @NotNull(message = "Vui lòng chọn loại dịch vụ")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private ServiceCategory category;
}

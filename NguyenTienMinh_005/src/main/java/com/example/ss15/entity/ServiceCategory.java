package com.example.ss15.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên loại dịch vụ không được để trống")
    @Size(min = 3, max = 100, message = "Tên loại dịch vụ phải từ 3 đến 100 ký tự")
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @NotNull(message = "Giá cước mở cửa không được để trống")
    @DecimalMin(value = "0.0", inclusive = true, message = "Giá cước mở cửa phải lớn hơn hoặc bằng 0")
    private Double baseFare;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vehicle> vehicles = new ArrayList<>();
}

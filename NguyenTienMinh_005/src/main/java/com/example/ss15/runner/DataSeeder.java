package com.example.ss15.runner;

import com.example.ss15.entity.ServiceCategory;
import com.example.ss15.entity.Vehicle;
import com.example.ss15.service.ServiceCategoryService;
import com.example.ss15.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final ServiceCategoryService categoryService;
    private final VehicleService vehicleService;

    @Override
    public void run(String... args) {
        if (categoryService.count() == 0 && vehicleService.count() == 0) {
            ServiceCategory bike = categoryService.save(ServiceCategory.builder().name("Bike").baseFare(10000.0).build());
            ServiceCategory car = categoryService.save(ServiceCategory.builder().name("Car 4 Seats").baseFare(25000.0).build());
            ServiceCategory vip = categoryService.save(ServiceCategory.builder().name("Plus/VIP").baseFare(50000.0).build());

            for (int i = 1; i <= 4; i++) vehicleService.save(sample("29-B" + i + "-12345", "Tài xế Bike " + i, 2020 + i, bike));
            for (int i = 1; i <= 4; i++) vehicleService.save(sample("30-C" + i + "-67890", "Tài xế Car " + i, 2018 + i, car));
            for (int i = 1; i <= 4; i++) vehicleService.save(sample("31-V" + i + "-88888", "Tài xế VIP " + i, 2017 + i, vip));
        }
    }

    private Vehicle sample(String plate, String driver, int year, ServiceCategory category) {
        return Vehicle.builder()
                .licensePlate(plate)
                .driverName(driver)
                .manufactureYear(year)
                .joinDate(LocalDate.now().minusDays(10))
                .isActive(true)
                .category(category)
                .build();
    }
}

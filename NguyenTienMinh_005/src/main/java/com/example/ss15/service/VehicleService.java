package com.example.ss15.service;

import com.example.ss15.entity.Vehicle;
import com.example.ss15.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VehicleService {
    private final VehicleRepository repository;

    public Page<Vehicle> findAll(Pageable pageable) { return repository.findAll(pageable); }
    public Vehicle findById(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy phương tiện")); }
    public Vehicle save(Vehicle vehicle) { return repository.save(vehicle); }
    public void delete(Long id) { repository.deleteById(id); }
    public long count() { return repository.count(); }
}

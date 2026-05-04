package com.example.ss15.service;

import com.example.ss15.entity.ServiceCategory;
import com.example.ss15.repository.ServiceCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceCategoryService {
    private final ServiceCategoryRepository repository;

    public List<ServiceCategory> findAll() { return repository.findAll(); }
    public Page<ServiceCategory> findAll(Pageable pageable) { return repository.findAll(pageable); }
    public ServiceCategory findById(Long id) { return repository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy loại dịch vụ")); }
    public ServiceCategory save(ServiceCategory category) { return repository.save(category); }
    public void delete(Long id) { repository.deleteById(id); }
    public long count() { return repository.count(); }
}

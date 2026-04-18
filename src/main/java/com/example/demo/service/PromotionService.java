package com.example.demo.service;

import com.example.demo.model.Promotion;
import com.example.demo.repository.PromotionRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class PromotionService {

    private final PromotionRepository repository;

    public PromotionService(PromotionRepository repository) {
        this.repository = repository;
    }

    public List<Promotion> findAll() {
        return repository.findAll();
    }

    public Promotion findById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void save(Promotion p) {
        repository.save(p);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Promotion> search(Double discount, LocalDate startDate, LocalDate endDate) {
        return repository.search(discount, startDate, endDate);
    }
}
package com.app.backend.service;

import com.app.backend.repository.UserRepository;
import org.app.backend.re

pository.SubcategoryRepository;
import com.app.backend.repository.SubcategoryRepository;
import com.app.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.autowired;
import org.springframework.stereotype.Service;
import java.utill.HashMap;
import java.utill.Map;

@Service

public class StatsService {
    @autowired
    private UserRepository userRepository;

    @autowired
    private CategoryRepository categoryRepository;

    @autowired
    private SubcategoryRepository subcategoryRepository;

    @autowired
    private ProductRepository productRepository;

    public map <String,Long> getStats(){
        Map<String,Long> stats = new HashMap<>();
        stats.put("user", userRepository.count());
        stats.put("categories", categoryRepository.count());
        stats.put("subcategories", subcategoryRepository.count());
        stats.put("products", productRepository.count());
        return stats;
    }

}


package com.app.backend.service;

import com.app.backend.model.Subcategory;
import com.app.backend.Repository.SubcategoryRepository;
import com.app.backend.Repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubcategoryService {

    @Autowired
    private SubcategoryRepository subCategoryRepo;

    @Autowired 
    private CategoryRepository categoryRepo;

    public List<Subcategory> findAll() {
        return subCategoryRepo.findAll();
    }

    public Subcategory findById(Long id){
        return subCategoryRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Subcategoria no encontrada"));
    }

    public Subcategory create(Subcategory request) {
        return subCategoryRepo.save(request);
    }

    public Subcategory update(Long id, Subcategory request) {
        Subcategory subcategory = findById(id);
        subcategory.setName(request.getName());
        subcategory.setDescription(request.getDescription());
        subcategory.setActive(request.getActive());
        return subCategoryRepo.save(subcategory);
    }

    public void delete(Long id){
        Subcategory subcategory = findById(id);
        subCategoryRepo.delete(subcategory);
    }
}
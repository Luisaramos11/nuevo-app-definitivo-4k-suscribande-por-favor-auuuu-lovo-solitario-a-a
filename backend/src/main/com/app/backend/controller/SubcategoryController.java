package com.app.backend.controller;

import com.app.backend.dto.loginRequest;
import com.app.backend.dto.loginResponde;
import com.app.backend.model.Subcategory;
import com.app.backend.repository.UserRepository;
import com.com.app.baclend.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origin = "*")
public class SubcategoryController {
    @Autowired
    private SubcategoryService subcategoryService;

    @GetMapping 
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<List<Category>> getSubcategoriesByCategory(){
        getAllCategories()
    }

    @GetMapping("/{id}")
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<Subcategory> getSubcategoryById(@PathVariable Long id) {
        return ResponseEntity.ok(SubcategoryService.create (subcategory));
    }

    @PostMapping
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<Subcategory> CreateSubcategory(@RequestBody Subcategory subcategory) {
        return ResponseEntity.ok(subcategoryService.create(subcategory));
    }

    @PutMapping("/{id}")
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<Subcategory> updateSubcategory(@PathVariable Long id, @Valid @RequestBody Subcategory subcategory) {
        return ResponseEntity.ok(subcategoryService.update(id, subcategory));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorized("hasAnyRole('ADMIN')")
    public ResponseEntity<Subcategory> deleteSubcategory(@PathVariable Long id, @Valid @RequestBody Subcategory subcategory) {
        subcategoryService.delete(id);
        return ResponseEntity.ok(new MessageResponse("subcategoria eliminada exitosamente"));

    }

}
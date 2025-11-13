package com.app.backend.controller;

import com.app.backend.dto.loginRequest;
import com.app.backend.dto.loginResponde;
import com.app.backend.model.Category;
import com.app.backend.repository.UserRepository;
import com.com.app.baclend.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origin = "*")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping 
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<List<Category>>{
    }

    @GetMapping("/{id}")
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        return ResponseEntity.ok(CategoryService.create (category));
    }

    @PostMapping
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<Category> CreateCategory(@RequestBody Category category) {
        return ResponseEntity.ok(categoryService.create(category));
    }

    @PutMapping("/{id}")
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id, @Valid @RequestBody Category category) {
        return ResponseEntity.ok(categoryService.update(id, category));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorized("hasAnyRole('ADMIN')")
    public ResponseEntity<Category> deleteCategory(@PathVariable Long id, @Valid @RequestBody Category category) {
        categoryService.delete(id);
        return ResponseEntity.ok(new MessageResponse("categoria eliminada exitosamente"));

    }

}
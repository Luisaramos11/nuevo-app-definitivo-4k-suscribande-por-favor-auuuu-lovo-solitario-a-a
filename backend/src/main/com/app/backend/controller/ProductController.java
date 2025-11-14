package com.app.backend.controller;

import com.app.backend.dto.loginRequest;
import com.app.backend.dto.loginResponde;
import com.app.backend.model.Product;
import com.app.backend.repository.ProductRepository;
import com.com.app.baclend.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origin = "*")
public class ProductController {
    @Autowired
    private ProductService productService

    @GetMapping 
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<List<Product>>{
    }

    @GetMapping("/{id}")
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(ProductService.create (product));
    }
        @GetMapping("/Category/{categoryId}")
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<Category> getProductsByCategory(@PathVariable Long categoryid) {
        return ResponseEntity.ok(productService.findByCategoryId (categoryId));
    }
        @GetMapping("/Subcategory/{subcategoryid}")
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<Subcategory> getProductsBySubcategory(@PathVariable Long subcategoryid) {
        return ResponseEntity.ok(productService.findBySubcategoryId (subcategoryId));
    }

    @PostMapping
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<Product> CreateProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.create(product));
    }

    @PutMapping("/{id}")
    @PreAuthorized("hasAnyRole('ADMIN', 'COORDINADOR')")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @Valid @RequestBody Product product) {
        return ResponseEntity.ok(productService.update(id, product));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorized("hasAnyRole('ADMIN')")
    public ResponseEntity<Product> deleteProduct(@PathVariable Long id, @Valid @RequestBody Product product) {
        productService.delete(id);
        return ResponseEntity.ok(new MessageResponse("producto eliminado exitosamente"));

    }

}
package org.esteban.springboot.springmvc.app.apicatalog.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.esteban.springboot.springmvc.app.apicatalog.dtos.ProductRequestDTO;
import org.esteban.springboot.springmvc.app.apicatalog.dtos.ProductResponseDTO;
import org.esteban.springboot.springmvc.app.apicatalog.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    public ResponseEntity<List<ProductResponseDTO>>findAll(){
        return ResponseEntity.ok(productService.findAll());
    }
    public ResponseEntity<ProductResponseDTO>findById(@PathVariable Long id){
        return ResponseEntity.ok(productService.findById(id));
    }
    public ResponseEntity<ProductResponseDTO>createProduct(@Valid @RequestBody ProductRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.create(dto));
    }
    public ResponseEntity<ProductResponseDTO>updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO dto){
        return ResponseEntity.ok(productService.update(id, dto));
    }
    public ResponseEntity<Void>deleteProduct(@PathVariable Long id){
        productService.delete(id);
         return ResponseEntity.noContent().build();
    }

}

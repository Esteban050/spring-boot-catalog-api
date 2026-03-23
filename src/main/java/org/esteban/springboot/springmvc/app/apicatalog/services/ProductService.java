package org.esteban.springboot.springmvc.app.apicatalog.services;

import lombok.RequiredArgsConstructor;
import org.esteban.springboot.springmvc.app.apicatalog.dtos.ProductRequestDTO;
import org.esteban.springboot.springmvc.app.apicatalog.dtos.ProductResponseDTO;
import org.esteban.springboot.springmvc.app.apicatalog.entities.Category;
import org.esteban.springboot.springmvc.app.apicatalog.entities.Product;
import org.esteban.springboot.springmvc.app.apicatalog.exception.ResourceNotFoundException;
import org.esteban.springboot.springmvc.app.apicatalog.repositories.CategoryRepository;
import org.esteban.springboot.springmvc.app.apicatalog.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public List<ProductResponseDTO> findAll() {
        return productRepository.findAll()
                .stream().map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProductResponseDTO findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El producto no encontrado con id" + id));
        return toDTO(product);
    }

    public ProductResponseDTO create(ProductRequestDTO dto){
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró la categoria del producto con id" + dto.getCategoryId()));
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());
        product.setStock(dto.getStock());
        product.setCategory(category);
        return toDTO(productRepository.save(product));
    }

    public ProductResponseDTO update(Long id, ProductRequestDTO dto){
       Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado por id" + id));
       Category category = categoryRepository.findById(dto.getCategoryId())
               .orElseThrow(() -> new ResourceNotFoundException("Categoria del producto no encontrada con id" + id));
       product.setName(dto.getName());
       product.setPrice(dto.getPrice());
       product.setStock(dto.getStock());
       product.setDescription(dto.getDescription());
       product.setCategory(category);

       return toDTO(productRepository.save(product));

    }
    public void delete(long id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado por id" + id));
        productRepository.deleteById(id);

    }


    private ProductResponseDTO toDTO(Product p) {
        return new ProductResponseDTO(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getStock(),
                p.getCategory().getName()
        );
    }
}

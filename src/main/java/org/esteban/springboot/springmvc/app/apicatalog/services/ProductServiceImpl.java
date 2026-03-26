package org.esteban.springboot.springmvc.app.apicatalog.services;

import lombok.RequiredArgsConstructor;
import org.esteban.springboot.springmvc.app.apicatalog.dtos.ProductRequestDTO;
import org.esteban.springboot.springmvc.app.apicatalog.dtos.ProductResponseDTO;
import org.esteban.springboot.springmvc.app.apicatalog.entities.Category;
import org.esteban.springboot.springmvc.app.apicatalog.entities.Product;
import org.esteban.springboot.springmvc.app.apicatalog.exception.ResourceNotFoundException;
import org.esteban.springboot.springmvc.app.apicatalog.mapper.ProductMapper;
import org.esteban.springboot.springmvc.app.apicatalog.repositories.CategoryRepository;
import org.esteban.springboot.springmvc.app.apicatalog.repositories.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Transactional(readOnly = true)
    @Override
    public Page<ProductResponseDTO> findAll(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(productMapper::toDTO);
    }

    @Transactional(readOnly = true)
    @Override
    public ProductResponseDTO findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id " + id));
        return productMapper.toDTO(product);
    }

    @Transactional
    @Override
    public ProductResponseDTO create(ProductRequestDTO dto){
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con id " + dto.getCategoryId()));
        
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());
        product.setStock(dto.getStock());
        product.setCategory(category);
        
        return productMapper.toDTO(productRepository.save(product));
    }

    @Transactional
    @Override
    public ProductResponseDTO update(Long id, ProductRequestDTO dto){
       Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado por id " + id));
       
       Category category = categoryRepository.findById(dto.getCategoryId())
               .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con id " + dto.getCategoryId()));
       
       product.setName(dto.getName());
       product.setPrice(dto.getPrice());
       product.setStock(dto.getStock());
       product.setDescription(dto.getDescription());
       product.setCategory(category);

       return productMapper.toDTO(productRepository.save(product));
    }

    @Transactional
    @Override
    public void delete(long id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado por id " + id));
        
        productRepository.delete(product);
    }
    
    @Transactional(readOnly = true)
    @Override
    public List<ProductResponseDTO> findByPrice(BigDecimal min, BigDecimal max){
        return productRepository.findByPriceBetween(min,max)
                .stream().map(productMapper::toDTO).toList();
    }
}
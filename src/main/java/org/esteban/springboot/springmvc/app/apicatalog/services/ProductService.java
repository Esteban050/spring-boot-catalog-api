package org.esteban.springboot.springmvc.app.apicatalog.services;

import org.esteban.springboot.springmvc.app.apicatalog.dtos.ProductRequestDTO;
import org.esteban.springboot.springmvc.app.apicatalog.dtos.ProductResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {
    Page<ProductResponseDTO> findAll(Pageable pageable);
    ProductResponseDTO findById(Long id);
    ProductResponseDTO create(ProductRequestDTO dto);
    ProductResponseDTO update(Long id, ProductRequestDTO dto);
    void delete(long id);
    List<ProductResponseDTO> findByPrice(BigDecimal min, BigDecimal max);
}

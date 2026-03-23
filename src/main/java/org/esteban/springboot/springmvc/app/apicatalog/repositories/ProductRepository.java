package org.esteban.springboot.springmvc.app.apicatalog.repositories;

import org.esteban.springboot.springmvc.app.apicatalog.entities.Category;
import org.esteban.springboot.springmvc.app.apicatalog.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByCategoryId(Long id);

    List<Product> findByPriceBetween(BigDecimal min, BigDecimal max);



}

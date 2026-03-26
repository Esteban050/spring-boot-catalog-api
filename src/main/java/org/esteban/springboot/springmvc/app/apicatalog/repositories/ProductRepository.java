package org.esteban.springboot.springmvc.app.apicatalog.repositories;

import org.esteban.springboot.springmvc.app.apicatalog.entities.Category;
import org.esteban.springboot.springmvc.app.apicatalog.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByCategoryId(Long id);

    List<Product> findByPriceBetween(BigDecimal min, BigDecimal max);



}

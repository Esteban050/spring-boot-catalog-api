package org.esteban.springboot.springmvc.app.apicatalog.repositories;

import org.esteban.springboot.springmvc.app.apicatalog.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByName(String name);
    Optional<Category> findByName(String name);
}

package com.ferreteria.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ferreteria.demo.model.Category;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICategoryRepository extends JpaRepository<Category,Long> {
    Optional<Category> findByIdAndDeletedFalse(Long id);
    List<Category> findByDeletedFalse();
}

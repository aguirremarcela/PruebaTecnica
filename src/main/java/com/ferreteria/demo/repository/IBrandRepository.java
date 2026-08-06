package com.ferreteria.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ferreteria.demo.model.Brand;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IBrandRepository extends JpaRepository<Brand,Long> {
    Optional<Brand> findByIdAndDeletedFalse(Long id);
    List<Brand> findByDeletedFalse();
}

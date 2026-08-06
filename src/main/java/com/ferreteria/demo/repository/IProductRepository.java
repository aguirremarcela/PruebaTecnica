package com.ferreteria.demo.repository;
import com.ferreteria.demo.dto.ProductResponseDTO;
import com.ferreteria.demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IProductRepository extends JpaRepository<Product,Long> {
    // Método para buscar producto activo por ID (no eliminado)
    Optional<Product> findByIdAndDeletedFalse(Long id);

    // Método para listar solo productos activos
    List<Product> findByDeletedFalse();
}

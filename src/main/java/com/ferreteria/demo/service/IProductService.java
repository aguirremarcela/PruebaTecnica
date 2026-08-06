package com.ferreteria.demo.service;

import com.ferreteria.demo.dto.ProductDTO;
import com.ferreteria.demo.dto.ProductResponseDTO;
import com.ferreteria.demo.model.Product;

import java.util.List;

public interface IProductService {
    //CRUD
    List<ProductResponseDTO> getProducts();
    Product getProduct(Long id);
    Product createProduct(ProductDTO prod);
    Product editProduct(Long id,ProductDTO prod);
    boolean deleteProduct(Long id);
}

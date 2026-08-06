package com.ferreteria.demo.controller;
import com.ferreteria.demo.dto.ProductDTO;
import com.ferreteria.demo.dto.ProductResponseDTO;
import com.ferreteria.demo.model.Product;
import com.ferreteria.demo.service.IProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/products")
public class ProductRestController {

    private final IProductService service;

    public ProductRestController(IProductService service) {
        this.service = service;
    }
    @GetMapping
    public List<ProductResponseDTO> getProducts(){
        return service.getProducts();
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getProduct(@PathVariable Long id){
        Product product= service.getProduct(id);
        if(product==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontro el producto");
        }
        return ResponseEntity.ok(product);
    }
    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody ProductDTO prod){
        Product productCreate= service.createProduct(prod);
        if(productCreate==null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No se pudo crear el producto");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(productCreate);
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id,@RequestBody ProductDTO prod)
    {
        Product editProduct= service.editProduct(id,prod);
        if(editProduct==null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No se pudo editar el producto");
        }
        return ResponseEntity.ok(editProduct);
    }

}

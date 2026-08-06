package com.ferreteria.demo.service;

import com.ferreteria.demo.dto.ProductDTO;
import com.ferreteria.demo.dto.ProductResponseDTO;
import com.ferreteria.demo.model.Brand;
import com.ferreteria.demo.model.Category;
import com.ferreteria.demo.model.Product;
import com.ferreteria.demo.repository.IBrandRepository;
import com.ferreteria.demo.repository.ICategoryRepository;
import com.ferreteria.demo.repository.IProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService implements IProductService{
    private final IProductRepository productRepository;
    private final IBrandRepository brandRepository;
    private final ICategoryRepository categoryRepository;
    //inyectamos la dependencia mediante constructor
    public ProductService(IProductRepository productRepository,IBrandRepository brandRepository,ICategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.brandRepository=brandRepository;
        this.categoryRepository=categoryRepository;
    }

    @Override
    public List<ProductResponseDTO> getProducts() {

        List<Product> products= productRepository.findByDeletedFalse();
        return products.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    private ProductResponseDTO convertToDTO(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setStock(product.getStock());

        // Solo obtener datos de la marca si existe
        if (product.getBrand() != null) {
            dto.setBrandName(product.getBrand().getName());

        }
        if(product.getCategory() != null){
            dto.setCategoryName(product.getCategory().getName());
        }

        return dto;
    }
    @Override
    public Product getProduct(Long id) {
        return productRepository.findByIdAndDeletedFalse(id)
                .orElse(null);
    }

    @Override
    public Product createProduct(ProductDTO productDTO) {
        Product product = new Product();
        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());
        product.setDescription(productDTO.getDescription());
        product.setStock(productDTO.getStock());
        product.setDeleted(false);

        if(productDTO.getIdBrand() != null){
            Brand brand = brandRepository.findById(productDTO.getIdBrand())
                    .orElseThrow(() -> new RuntimeException("Marca no encontrada con ID: " + productDTO.getIdBrand()));
            product.setBrand(brand);
        }
        if(productDTO.getIdCategory()!=null){
            Category category=categoryRepository.findById(productDTO.getIdCategory()).orElseThrow(()-> new RuntimeException("Categoria no encontrada con ID: "+ productDTO.getIdCategory()));
            product.setCategory(category);
        }

        return productRepository.save(product);
    }

    @Override
    public Product editProduct(Long id, ProductDTO prod) {
        Product existente= getProduct(id);
       boolean valido= ValidarDato(prod);
        if(!valido)
            return null;
        existente.setName(prod.getName());

        existente.setPrice(prod.getPrice());
        existente.setStock(prod.getStock());
        existente.setDescription(prod.getDescription());
        if (prod.getIdBrand() != null) {
            Brand brand = brandRepository.findById(prod.getIdBrand())
                    .orElseThrow(() -> new RuntimeException("Marca no encontrada con ID: " + prod.getIdBrand()));
            existente.setBrand(brand);
        }
        if (prod.getIdCategory() != null) {
            Category category = categoryRepository.findById(prod.getIdCategory())
                    .orElseThrow(() -> new RuntimeException("Categoria no encontrada con ID: " + prod.getIdCategory()));
            existente.setCategory(category);
        }
        return productRepository.save(existente);
    }

    @Override
    public boolean deleteProduct(Long id) {
        Product prodExistente=getProduct(id);
        if(prodExistente== null)
            return false;
        prodExistente.setDeleted(true);
        productRepository.save(prodExistente);
        return true;
    }
    public boolean ValidarDato(ProductDTO productDto){
        if(productDto== null)return false;
        return productDto.getName() != null && !productDto.getName().isBlank()
                && productDto.getIdBrand() != null
                && productDto.getIdCategory() != null
                && productDto.getDescription() != null && !productDto.getDescription().isBlank()
                && productDto.getPrice() != null && productDto.getPrice() > 0
                 && productDto.getStock() >= 0;
    }
}

package com.ferreteria.demo.dto;

public class ProductDTO {
    private Long id;
    private String name;
    private Double price;
    private String description;
    private int stock;
    private Long idBrand;
    private Long idCategory;

    public ProductDTO() {

    }

    public ProductDTO(String name, Double price, String description, int stock, Long idBrand, Long idCategory) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.stock = stock;
        this.idBrand = idBrand;
        this.idCategory = idCategory;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Long getIdBrand() {
        return idBrand;
    }

    public void setIdBrand(Long idBrand) {
        this.idBrand = idBrand;
    }

    public Long getIdCategory() {
        return idCategory;
    }

    public void setIdCategory(Long idCategory) {
        this.idCategory = idCategory;
    }
}

package com.ferreteria.demo.model;

import jakarta.persistence.*;


@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    // Relación con Brand (Muchos productos tienen una marca)
    @ManyToOne
    @JoinColumn(name = "id_brand")
    private Brand brand;

    // Relación con Category (Muchos productos tienen una categoría)
    @ManyToOne
    @JoinColumn(name = "id_category")
    private Category category;
    private Double  price;
    private int stock;
    private String description;
    private Boolean deleted;

    public Product() {
    }
    public Product(Long id, String name, Brand brand, Category category, Double price, int stock, String description,Boolean deleted) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.description = description;
        this.deleted=deleted;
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

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public Boolean getDeleted(){return deleted;}
    public void setDeleted(Boolean deleted)
    {
        this.deleted=deleted;
    }

}

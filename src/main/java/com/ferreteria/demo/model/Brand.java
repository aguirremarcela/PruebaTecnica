package com.ferreteria.demo.model;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Brand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    // Para borrado lógico también
    private Boolean deleted = false;

    // Relación con Productos (una marca tiene muchos productos)
    @OneToMany(mappedBy = "brand")
    private List<Product> products = new ArrayList<>();
    public Brand() {}

    public Brand(Long id,String name, String description,Boolean deleted) {
        this.id=id;
        this.name = name;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}

package com.ferreteria.demo.service;

import com.ferreteria.demo.model.Category;

import java.util.List;

public interface ICategoryService {
    List<Category> getCategories();
    Category getCategory(Long id);
    Category createCategory(Category prod);
    Category editCategory(Long id,Category prod);
    boolean deleteCategory(Long id);
}

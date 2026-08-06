package com.ferreteria.demo.service;

import com.ferreteria.demo.model.Category;
import com.ferreteria.demo.repository.ICategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService implements ICategoryService{
    private final ICategoryRepository repository;
    /*inyectamos la dependencia mediante constructor*/
    public CategoryService(ICategoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Category> getCategories() {
        return repository.findByDeletedFalse();
    }

    @Override
    public Category getCategory(Long id) {
        return repository.findByIdAndDeletedFalse(id).orElse(null);
    }

    @Override
    public Category createCategory(Category category) {
        if(!validarDato(category)) return null;
        return repository.save(category);
    }

    @Override
    public Category editCategory(Long id, Category category)
    {
        Category existente= getCategory(id);
        boolean valido= validarDato(category);
        if(!valido)
            return null;
        existente.setName(category.getName());
        existente.setDescription(category.getDescription());
        return repository.save(existente);
    }

    @Override
    public boolean deleteCategory(Long id) {
        Category categoryExistente=getCategory(id);
        if(categoryExistente== null)
            return false;
        categoryExistente.setDeleted(true);
        repository.save(categoryExistente);
        return true;
    }

    public static boolean validarDato(Category category){
        if (category== null){
            return false;
        }
        return category.getName() != null && !category.getName().isBlank()
                && category.getDescription() != null
                && !category.getDescription().isBlank();
    }
}

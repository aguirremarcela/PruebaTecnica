package com.ferreteria.demo.controller;


import com.ferreteria.demo.model.Brand;
import com.ferreteria.demo.model.Category;
import com.ferreteria.demo.service.ICategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categories")
public class CategoryWebController {
    private final ICategoryService service;

    public CategoryWebController(ICategoryService service) {
        this.service = service;
    }
    @GetMapping
    public String GetBrands(Model model){
        model.addAttribute(
                "categories",
                service.getCategories()
        );
        return "categories/categorylist";
    }
    //para mostrar la vista de un nuevo proucto
    @GetMapping("/new")
    public String newFormulario(Model model){
        model.addAttribute("category", new Category());
        model.addAttribute("title","nuevo categoria");
        return "categories/categoryform";
    }
    //Para guardar el formulario
    @PostMapping("/create")
    public String createBrand(@ModelAttribute Category category, Model model){
        Category result;
        if(category .getId()==null){
            result=service.createCategory(category);
        }
        else{
            result=service.editCategory(category.getId(),category);
        }
        if(result== null){
            model.addAttribute("category",category);
            model.addAttribute("title",category.getId()==null ?"Registrar categoria":"Editar categoria");
            model.addAttribute("error",
                    "Revisa los datos.");
            return "categories/categoryform";

        }
        return"redirect:/categories";
    }
    @GetMapping("/edit/{id}")
    public String viewFormEdit(@PathVariable Long id, Model model){
        Category category=service.getCategory(id);
        if(category == null){
            return "redirect:/categories";
        }
        model.addAttribute("category",category);
        model.addAttribute("title","Editar categoria");
        return "/categories/categoryform";
    }
    @PostMapping("/delete/{id}")
    public String deleteBrand(@PathVariable Long id){
        service.deleteCategory(id);
        return "redirect:/categories";
    }
}

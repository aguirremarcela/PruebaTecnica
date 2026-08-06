package com.ferreteria.demo.controller;

import com.ferreteria.demo.model.Brand;
import com.ferreteria.demo.service.IBrandService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/brands")
public class BrandWebController {
 private final IBrandService service;
 public BrandWebController(IBrandService service){
     this.service=service;
 }
    @GetMapping
    public String GetBrands(Model model){
        model.addAttribute(
                "brands",
                service.getBrands()
        );
        return "brands/brandlist";
    }
    //para mostrar la vista de un nuevo proucto
    @GetMapping("/new")
    public String newFormulario(Model model){
        model.addAttribute("brand", new Brand());
        model.addAttribute("title","nuevo marca");
        return "brands/brandform";
    }
    //Para guardar el formulario
    @PostMapping("/create")
    public String createBrand(@ModelAttribute Brand brand, Model model){
        Brand result;
        if(brand .getId()==null){
            result=service.createBrand(brand);
        }
        else{
            result=service.editBrand(brand.getId(),brand);
        }
        if(result== null){
            model.addAttribute("brand",brand);
            model.addAttribute("title",brand.getId()==null ?"Registrar marca":"Editar marca");
            model.addAttribute("error",
                    "Revisa los datos.");
            return "brands/brandform";

        }
        return"redirect:/brands";
    }
    @GetMapping("/edit/{id}")
    public String viewFormEdit(@PathVariable Long id, Model model){
        Brand brand=service.getBrand(id);
        if(brand == null){
            return "redirect:/brands";
        }
        model.addAttribute("brand",brand);
        model.addAttribute("title","Editar marca");
        return "/brands/brandform";
    }
    @PostMapping("/delete/{id}")
    public String deleteBrand(@PathVariable Long id){
     service.deleteBrand(id);
       return "redirect:/brands";
    }

}

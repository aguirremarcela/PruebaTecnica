package com.ferreteria.demo.controller;

import com.ferreteria.demo.dto.ProductDTO;
import com.ferreteria.demo.model.Product;
import com.ferreteria.demo.service.IBrandService;
import com.ferreteria.demo.service.ICategoryService;
import com.ferreteria.demo.service.IProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductWebController {
    private final IProductService service;
    private final IBrandService brandService;
    private final ICategoryService categoryService;


    public ProductWebController(IProductService service,IBrandService brandService, ICategoryService categoryService) {

        this.service = service;
        this.brandService=brandService;
        this.categoryService=categoryService;
    }
    //Para traer lista de productos
    @GetMapping
    public String GetProducts(Model model){
        model.addAttribute(
                "products",
                service.getProducts()
        );
        return "products/list";
    }
    //para mostrar la vista de un nuevo proucto
    @GetMapping("/new")
    public String newFormulario(Model model){
        model.addAttribute("product", new ProductDTO());
        model.addAttribute("brands", brandService.getBrands());
        model.addAttribute("categories", categoryService.getCategories());
        model.addAttribute("title","nuevo producto");
        return "products/form";
    }
    //Para guardar el formulario
    @PostMapping("/create")
    public String createProduct(@ModelAttribute ProductDTO product, Model model){
        Product result;
        if(product .getId()==null){
            result=service.createProduct(product);
        }
        else{
            result=service.editProduct(product.getId(),product);
        }
        if(result== null){
            model.addAttribute("product",product);
            model.addAttribute("brands", brandService.getBrands());
            model.addAttribute("categories", categoryService.getCategories());
            model.addAttribute("title",product.getId()==null ?"Registrar producto":"Editar producto");
            model.addAttribute("error",
                    "Revisa los datos.Nombre, marca y el stock no puede ser vacios o nulos"+
                    "El precio debe ser mayor a 0");
            return "products/form";

        }
        return"redirect:/products";
    }
    @GetMapping("/edit/{id}")
    public String viewFormEdit(@PathVariable Long id,Model model){
        Product prod=service.getProduct(id);
        if(prod == null){
            return "redirect:/products";
        }
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(prod.getId());
        productDTO.setName(prod.getName());
        productDTO.setPrice(prod.getPrice());
        productDTO.setDescription(prod.getDescription());
        productDTO.setStock(prod.getStock());

        // 👈 Asignar IDs para los selects
        if (prod.getBrand() != null) {
            productDTO.setIdBrand(prod.getBrand().getId());
        }
        if (prod.getCategory() != null) {
            productDTO.setIdCategory(prod.getCategory().getId());
        }

        // 👈 Agregar listas para los selects
        model.addAttribute("product", productDTO);
        model.addAttribute("brands", brandService.getBrands());
        model.addAttribute("categories", categoryService.getCategories());
        model.addAttribute("title","Editar producto");
        return "/products/form";
    }

}

package com.ferreteria.demo.service;

import com.ferreteria.demo.model.Brand;


import java.util.List;


public interface IBrandService {
    List<Brand> getBrands();
    Brand getBrand(Long id);
    Brand createBrand(Brand prod);
    Brand editBrand(Long id,Brand prod);
    boolean deleteBrand(Long id);
}

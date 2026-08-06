package com.ferreteria.demo.service;

import com.ferreteria.demo.model.Brand;
import com.ferreteria.demo.repository.IBrandRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandService implements IBrandService{

    private final IBrandRepository repository;
    /*inyectamos la dependencia mediante constructor*/
    public BrandService(IBrandRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Brand> getBrands() {
        return repository.findByDeletedFalse();
    }

    @Override
    public Brand getBrand(Long id) {
        return repository.findByIdAndDeletedFalse(id).orElse(null);
    }

    @Override
    public Brand createBrand(Brand brand) {
        boolean valido= ValidarDato(brand);
        if(!valido) return null;
        return repository.save(brand);

    }

    @Override
    public Brand editBrand(Long id, Brand brand) {

        Brand existente= getBrand(id);
        boolean valido= ValidarDato(brand);
        if(!valido)
            return null;
        existente.setName(brand.getName());
        existente.setDescription(brand.getDescription());
        return repository.save(existente);
    }

    @Override
    public boolean deleteBrand(Long id)
    {
        Brand brandExistente=getBrand(id);
        if(brandExistente== null)
            return false;
        brandExistente.setDeleted(true);
        repository.save(brandExistente);
        return true;
    }
    private boolean ValidarDato(Brand brand){
        if(brand== null)return false;
        return brand.getName() != null && !brand.getName().isBlank()
                && brand.getDescription() != null
                && !brand.getDescription().isBlank();
    }
}

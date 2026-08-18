package com.yaider.springboot.di.app.springboot_di.services;

import com.yaider.springboot.di.app.springboot_di.models.Product;
import com.yaider.springboot.di.app.springboot_di.repositories.IProductRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements IProductService {

    private final IProductRepository repository;
    @Value("${config.price.tax}")
    private Double tax;

    public ProductServiceImpl(@Qualifier("productJson") IProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Product> findAll(){
        return repository.findAll().stream()
                .map(p -> {
                    Double priceImp = p.getPrice() * tax;
                    // Product newProd = p.clone();
                    // newProd.setPrice(priceImp.longValue());
                    // return newProd;
                    p.setPrice(priceImp.longValue());
                    return  p;
                }).toList();
    }

    @Override
    public Product findById(Long id){
        return repository.findById(id);
    }

}

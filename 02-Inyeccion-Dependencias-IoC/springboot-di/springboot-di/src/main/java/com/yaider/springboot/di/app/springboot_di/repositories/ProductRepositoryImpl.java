package com.yaider.springboot.di.app.springboot_di.repositories;

import com.yaider.springboot.di.app.springboot_di.models.Product;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.web.context.annotation.RequestScope;

import java.util.Arrays;
import java.util.List;

@Primary
@Repository("ProductList")
public class ProductRepositoryImpl implements IProductRepository {
    private List<Product> data;

    public ProductRepositoryImpl(){
        this.data = Arrays.asList(
                new Product(1L, "Memoria corsair 32", 300L),
                new Product(2L, "Cpu Intel Core i9", 8500L),
                new Product(3L, "Teclado Razer 60%", 180L),
                new Product(4L, "MotherBoard Gigabyte", 490L)
        );
    }

    @Override
    public List<Product> findAll(){
        return data;
    }

    @Override
    public Product findById(Long id) {
        Product product =
                data.stream()
                        .filter(p-> p.getId() == id)
                        .findFirst()
                        .orElse(null);
        return product;
    }


}

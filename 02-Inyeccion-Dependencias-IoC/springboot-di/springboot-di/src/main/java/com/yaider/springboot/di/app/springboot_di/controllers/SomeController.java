package com.yaider.springboot.di.app.springboot_di.controllers;

import com.yaider.springboot.di.app.springboot_di.models.Product;
import com.yaider.springboot.di.app.springboot_di.services.IProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SomeController {

    private final IProductService service;

    public SomeController(IProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> list(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable() Long id){
        return service.findById(id);
    }
}

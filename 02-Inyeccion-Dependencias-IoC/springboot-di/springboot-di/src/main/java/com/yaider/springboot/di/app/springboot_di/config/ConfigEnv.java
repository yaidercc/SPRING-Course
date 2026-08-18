package com.yaider.springboot.di.app.springboot_di.config;

import com.yaider.springboot.di.app.springboot_di.repositories.IProductRepository;
import com.yaider.springboot.di.app.springboot_di.repositories.ProductRepositoryJson;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.io.Resource;


@Configuration
@PropertySource("classpath:configuration.properties")
public class ConfigEnv {

    @Value("classpath:product.json")
    private Resource resource;

    @Bean("productJson")
    public IProductRepository productRepositoryJson(){
        return new ProductRepositoryJson(resource);
    }
}

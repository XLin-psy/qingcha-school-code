package com.example.springbootdemo4;

import com.example.springbootdemo4.mapper.ProductMapper;
import com.example.springbootdemo4.pojo.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class Springbootdemo4ApplicationTests {

    @Autowired
    ProductMapper productMapper;

    @Test
    public void findAllProduct() {
        List<Product> ps =  productMapper.findAll("");
        for (Product p : ps) {
            System.out.println("p.getpName():"+ p.getPName());
        }
    }

    @Test
    public void findProductById() {
        Product p=  productMapper.findProductById(42);
        System.out.println(p.getPName());
    }

}

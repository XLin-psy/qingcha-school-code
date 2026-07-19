package com.example.springbootdemo2;

import com.example.springbootdemo2.mapper.ProductMapper;
import com.example.springbootdemo2.pojo.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class Springbootdemo2ApplicationTests {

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
        Product p=  productMapper.findProductById(1);
        System.out.println(p.getPName());
    }

}

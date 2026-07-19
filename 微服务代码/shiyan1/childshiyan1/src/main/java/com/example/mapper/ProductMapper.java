package com.example.mapper;


import com.example.entity.Product;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface ProductMapper {
    @Select("SELECT * FROM products")
    List<Product> findAll();

    @Insert("INSERT INTO products(name, price, description) VALUES(#{name}, #{price}, #{description})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Product product);
}
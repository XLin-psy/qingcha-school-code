package com.example.springbootdemo4.mapper;

import com.example.springbootdemo4.pojo.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper
@Component
public interface ProductMapper {
    /**
     * 查找所有商品（可以带搜索内容查询）
     * @param queryValue 搜索内容
     * @return  返回商品集合
     */
    List<Product> findAll(@Param("pName")String queryValue);

    int addProduct(Product p);

    int delete(int id);

    Product findProductById(int id);

    int updateProduct(Product product);
}

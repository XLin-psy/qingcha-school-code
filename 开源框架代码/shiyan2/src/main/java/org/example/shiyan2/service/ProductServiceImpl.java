package org.example.shiyan2.service;

import org.example.shiyan2.dao.ProductDao;
import org.example.shiyan2.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductDao productDao;

    @Override
    public List<Product> getAllProducts() {
        return productDao.getAllProducts();
    }

    @Override
    public Product getProductById(Integer id) {
        return productDao.getProductById(id);
    }

    @Override
    public void addProduct(Product product) {
        productDao.addProduct(product);
    }

    @Override
    public void updateProduct(Product product) {
        productDao.updateProduct(product);
    }

    @Override
    public void deleteProduct(Integer id) {
        productDao.deleteProduct(id);
    }

    @Override
    public List<Product> searchProducts(String keyword) {
        return productDao.searchProducts(keyword);
    }
}
package org.example.shiyan2;

import org.example.shiyan2.dao.ProductDao;
import org.example.shiyan2.entity.Product;
import org.example.shiyan2.service.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class ProductServiceTest {

    @Mock
    private ProductDao productDao;

    @InjectMocks
    private ProductServiceImpl productService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetProductById() {
        Integer productId = 1;
        Product mockProduct = new Product();
        mockProduct.setId(productId);
        mockProduct.setName("Test Product");
        mockProduct.setPrice(19.99);

        when(productDao.getProductById(productId)).thenReturn(mockProduct);

        Product result = productService.getProductById(productId);

        assertNotNull(result);
        assertEquals(productId, result.getId());
        verify(productDao, times(1)).getProductById(productId);
    }

    @Test
    public void testAddProduct() {
        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(19.99);

        productService.addProduct(product);

        verify(productDao, times(1)).addProduct(product);
    }

    @Test
    public void testUpdateProduct() {
        Product product = new Product();
        product.setId(1);
        product.setName("Updated Product");
        product.setPrice(29.99);

        productService.updateProduct(product);

        verify(productDao, times(1)).updateProduct(product);
    }

    @Test
    public void testDeleteProduct() {
        Integer productId = 1;

        productService.deleteProduct(productId);

        verify(productDao, times(1)).deleteProduct(productId);
    }

    @Test
    public void testSearchProducts() {
        String keyword = "Test";
        Product product1 = new Product();
        product1.setId(1);
        product1.setName("Test Product 1");
        product1.setPrice(19.99);

        Product product2 = new Product();
        product2.setId(2);
        product2.setName("Test Product 2");
        product2.setPrice(29.99);

        List<Product> mockProducts = Arrays.asList(product1, product2);

        when(productDao.searchProducts(keyword)).thenReturn(mockProducts);

        List<Product> result = productService.searchProducts(keyword);

        assertNotNull(result);
        assertEquals(mockProducts.size(), result.size());
        verify(productDao, times(1)).searchProducts(keyword);
    }
}
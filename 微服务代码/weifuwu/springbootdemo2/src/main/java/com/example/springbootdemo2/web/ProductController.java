package com.example.springbootdemo2.web;

import com.example.springbootdemo2.mapper.ProductMapper;
import com.example.springbootdemo2.pojo.Product;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RequestMapping("/productController")
@RestController
public class ProductController {

    @Resource
    ProductMapper productMapper;

    /**
     * @param m
     * @param start 接受当前是第几页, 默认值是1
     * @param size  每页显示多少条数据, 默认值是5
     * @return 返回字符串listProduct：跳转到listCategory.jsp
     */
    @RequestMapping("/listProduct")
    public PageInfo<Product> listProduct(Model m, @RequestParam(value = "start", defaultValue = "0") int start,
                                         @RequestParam(value = "size", defaultValue = "5") int size,
                                         @RequestParam(value = "queryValue", defaultValue = "") String queryValue) {
        System.out.println("start:"+start);

        // 根据start,size进行分页，并且设置id 倒排序
        PageHelper.startPage(start, size,   "id desc");
        // 返回当前分页的集合
        List<Product> products = productMapper.findAll(queryValue);
        System.out.println(products);
        // 根据返回的集合，创建PageInfo对象
        PageInfo<Product> page = new PageInfo<>(products);
        System.out.println(page);
        return page;
    }

    @RequestMapping("/addProduct")
    public int addProduct(Product p) throws Exception {
        int i = productMapper.addProduct(p);

        return i;
    }

    @RequestMapping("/deleteProduct")
    public int deleteProduct(int id) throws Exception {
        int i = productMapper.delete(id);
        return i;
    }

    @RequestMapping("/editProduct")
    public Product findProductById(int id) throws Exception {
        Product p = productMapper.findProductById(id);
        return p;
    }

    @RequestMapping("/updateProduct")
    public int updateProduct(Product p) throws Exception {
        int i = productMapper.updateProduct(p);
        return i;
    }
}

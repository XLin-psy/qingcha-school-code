package com.example.springbootdemo3.web;

import com.example.springbootdemo3.mapper.ProductMapper;
import com.example.springbootdemo3.pojo.Product;
import com.example.springbootdemo3.util.JsonResult;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/productController")
@RestController
public class ProductController {

    @Autowired
    ProductMapper productMapper;

    /**
     * @param m
     * @param start 接受当前是第几页, 默认值是1
     * @param size  每页显示多少条数据, 默认值是5
     * @return 返回字符串listProduct：跳转到listCategory.jsp
     */
    @RequestMapping("/listProduct")
    public JsonResult listProduct(Model m, @RequestParam(value = "start", defaultValue = "0") int start,
                                  @RequestParam(value = "size", defaultValue = "5") int size,
                                  @RequestParam(value = "queryValue", defaultValue = "") String queryValue) {
        System.out.println("start:" + start);

        // 根据start,size进行分页，并且设置id 倒排序
        PageHelper.startPage(start, size, "id desc");
        // 返回当前分页的集合
        List<Product> products = productMapper.findAll(queryValue);
        // 根据返回的集合，创建PageInfo对象
        PageInfo<Product> page = new PageInfo<>(products);
        return JsonResult.success().data("page", page).mess("获取商品列表成功");
    }

    @RequestMapping("/addProduct")
    public JsonResult addProduct(Product p) throws Exception {
        int i = productMapper.addProduct(p);

        return JsonResult.success().mess("新增商品成功");
    }

    @RequestMapping("/deleteProduct")
    public JsonResult deleteProduct(int id) throws Exception {
        int i = productMapper.delete(id);
        return JsonResult.success().mess("删除商品成功");
    }

    @RequestMapping("/editProduct")
    public JsonResult findProductById(int id) throws Exception {
        Product p = productMapper.findProductById(id);
        return JsonResult.success().data("p", p);
    }

    @RequestMapping("/updateProduct")
    public JsonResult updateProduct(Product p) throws Exception {
        int i = productMapper.updateProduct(p);
        return JsonResult.success().mess("更新商品成功");
    }
}

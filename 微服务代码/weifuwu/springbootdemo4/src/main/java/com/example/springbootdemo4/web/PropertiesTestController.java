package com.example.springbootdemo4.web;

import com.example.springbootdemo4.pojo.MicroServiceUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/properties")
@RestController
public class PropertiesTestController {
    @Value("${server.port}")
    String port;

    private static final Logger LOGGER = LoggerFactory.getLogger(PropertiesTestController.class);

    @Autowired
    private MicroServiceUrl microServiceUrl;

    @RequestMapping("/getOne")
    public void getProperties() {
        System.out.println(port);
    }

    @RequestMapping("/getMany")
    public void getManyProperties() {
        LOGGER.info("=====获取的订单服务地址为：{}", microServiceUrl.getOrderUrl());
        LOGGER.info("=====获取的用户服务地址为：{}", microServiceUrl.getUserUrl());
        LOGGER.info("=====获取的购物车服务地址为：{}", microServiceUrl.getShoppingUrl());
    }
}

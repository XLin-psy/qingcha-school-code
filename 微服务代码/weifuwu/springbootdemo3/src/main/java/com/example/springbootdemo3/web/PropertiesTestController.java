package com.example.springbootdemo3.web;

import com.example.springbootdemo3.pojo.MicroServiceUrl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RequestMapping("/properties")
@RestController
@Slf4j
public class PropertiesTestController {

//    private static final Logger LOGGER = LoggerFactory.getLogger(PropertiesTestController.class);

    @Value("${server.port}")
    String port;

    @Resource
    private MicroServiceUrl microServiceUrl;

    @RequestMapping("/getOne")
    public void getProperties() {
//        System.out.println(port);
        log.debug(port);
    }

    @RequestMapping("/getMany")
    public void getManyProperties() {
        log.info("=====获取的订单服务地址为：{}", microServiceUrl.getOrderUrl());
        log.info("=====获取的用户服务地址为：{}", microServiceUrl.getUserUrl());
        log.info("=====获取的购物车服务地址为：{}", microServiceUrl.getShoppingUrl());
    }
}

package com.example.springbootdemo3.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/slf4j")
/*@Slf4j*/
public class Slf4jTestController {
    private final static Logger logger = LoggerFactory.getLogger(Slf4jTestController.class);

    @RequestMapping("/log")
    public String testLog() {
        logger.debug("=====测试日志debug级别打印====");
        logger.info("======测试日志info级别打印=====");
        logger.error("=====测试日志error级别打印====");
        logger.warn("======测试日志warn级别打印=====");
        // 可以使用占位符打印出一些参数信息
        String str1 = "https://www.baidu.com/";
        String str2 = "https://jingyan.baidu.com/";
        logger.info("======百度搜索地址：{}；百度经验地址：{}", str1, str2);

        /*log.debug("slf4j注解优化--debug日志级别打印");
        log.info("slf4j注解优化--info日志级别打印");*/
        return "success";
    }
}
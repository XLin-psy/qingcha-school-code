package com.qst.helloconfig;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class HelloConfigApplication {

    public static void main(String[] args)  throws Exception{
//        SpringApplication.run(HelloConfigApplication.class, args);
        ConfigurableApplicationContext applicationContext= SpringApplication.run(HelloConfigApplication.class, args);
        while(true) {
            String username = applicationContext.getEnvironment().getProperty("db.username");
            String password = applicationContext.getEnvironment().getProperty("db.password");
            System.out.println("db.username=" + username + ",db.password=" + password);
            TimeUnit.SECONDS.sleep(1);     //睡眠1秒
        }
    }
}

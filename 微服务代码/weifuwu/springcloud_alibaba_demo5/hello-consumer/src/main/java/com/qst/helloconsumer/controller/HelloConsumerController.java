package com.qst.helloconsumer.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.qst.hellocommon.Name;
import com.qst.hellocommon.Result;
import com.qst.hellocommon.User;
import com.qst.helloconsumer.service.HelloFeignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.util.List;

@RestController
public class HelloConsumerController {

    @Resource
    private HelloFeignService helloFeignService;

    @SentinelResource(value = "enter")
    @GetMapping(value = "/enter/{username}")
    public String sayHello(@PathVariable String username) {
        return helloFeignService.sayHello(username);
    }

    @Autowired
    RestTemplate restTemplate;
    @Autowired
    DiscoveryClient discoveryClient;

    @GetMapping(value = "/enter1/{username}")
    public String sayHello1(@PathVariable String username){
        List<ServiceInstance> instances = discoveryClient.getInstances("hello-provider-service");
        //返回：http://192.168.100.106:8081
        String rootUrl=instances.get(0).getUri().toString();

        String serviceUrl=rootUrl+"/greet/"+username;

        ResponseEntity<String> responseEntity=
                restTemplate.getForEntity(serviceUrl,String.class);
        String result=responseEntity.getBody();
        return result;
    }

    @Autowired
    private LoadBalancerClient loadBalancerClient;
    @GetMapping(value = "/enter2/{username}")
    public String sayHello2(@PathVariable String username){
        ServiceInstance instance = loadBalancerClient.choose("hello-provider-service");
        String rootUrl=instance.getUri().toString();

        String serviceUrl=rootUrl+"/greet/"+username;

        ResponseEntity<String> responseEntity=
                restTemplate.getForEntity(serviceUrl,String.class);
        String result=responseEntity.getBody();
        return result;
    }

    /*@GetMapping(value = "/enter3/{username}")
    public String sayHello3(@PathVariable String username){
        String rootUrl="http://hello-provider-service";  //指定微服务的虚拟地址
        String serviceUrl=rootUrl+"/greet/"+username;

        ResponseEntity<String> responseEntity=
                restTemplate.getForEntity(serviceUrl,String.class);
        String result=responseEntity.getBody();
        return result;
    }*/

    @GetMapping(value = "/list")
    public String showServices() {
        List<String> services=discoveryClient.getServices();
        for(String service:services)
            System.out.println("服务名: "+service);

        List<ServiceInstance> instances = discoveryClient.getInstances("hello-provider-service");
        for(ServiceInstance instance:instances)
            System.out.println("URI: "+instance.getUri());

        return "ok";
    }

    @GetMapping(value = "/testname")
    public Result testName() {
        Name name = new Name("xiaoming", "zhang");
        return helloFeignService.testName(name);
    }

    @GetMapping(value = "/testuser")
    public Result testUser() {
        Name name = new Name("xiaoming", "zhang");
        User user=new User(1,name);
        return helloFeignService.testUser(user);
    }
}


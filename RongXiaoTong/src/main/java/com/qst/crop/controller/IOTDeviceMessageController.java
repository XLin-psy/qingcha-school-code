package com.qst.crop.controller;

import com.qst.crop.entity.IOTDeviceMessage;
import com.qst.crop.service.IOTDeviceMessageService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Api(tags = "IOT平台参数配置接口")
@RestController
@RequestMapping("/iot")
@CrossOrigin
public class IOTDeviceMessageController {
    @Autowired
    IOTDeviceMessageService service;
    @GetMapping("/message/{code}")
    public IOTDeviceMessage getByCode(@PathVariable("code")String code){
        IOTDeviceMessage message = service.getByCode(code);
        return message;
    }
}

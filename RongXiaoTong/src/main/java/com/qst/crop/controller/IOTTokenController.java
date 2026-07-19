package com.qst.crop.controller;

import com.qst.crop.common.Result;
import com.qst.crop.entity.IOTDeviceMessage;
import com.qst.crop.service.IOTDeviceMessageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.xml.crypto.Data;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Api(tags = "IOT平台Token获取模块")
@RestController
@RequestMapping("/iotMessage")
@CrossOrigin
public class IOTTokenController {
    private static String token=null;
    private static Date expirationTime=new Date();
    @Autowired
    RestTemplate restTemplate;
    @Autowired
    IOTDeviceMessageService service;
    @ApiOperation(value = "获取IOT平台的token")
    @GetMapping("/getiottoken/{code}")
    public String getToken(@PathVariable("code")String code){
//        如果没有token或者token过期，则重新生成
        if (token==null||expirationTime.after(new Date())){
            IOTDeviceMessage message = service.getByCode(code);
            String url ="https://".concat(message.getIAMEndpoint()).concat("/v3/auth/tokens");
            String extraData="{\n" +
                    "\t\"auth\":{\n" +
                    "\t\t\"identity\":{\n" +
                    "\t\t\t\"methods\":[\"password\"],\n" +
                    "\t\t\t\"password\":{\n" +
                    "\t\t\t\t\"user\":{\n" +
                    "\t\t\t\t\t\"name\":\""+message.getIAMUserName()+"\",\n" +
                    "\t\t\t\t\t\"password\":\""+message.getIAMPassword()+"\",\n" +
                    "\t\t\t\t\t\"domain\":{\n" +
                    "\t\t\t\t\t\t\"name\":\""+message.getIAMDomainId()+"\"\n" +
                    "\t\t\t\t\t}\n" +
                    "\t\t\t\t}\n" +
                    "\t\t\t}\n" +
                    "\t\t},\n" +
                    "\t\t\"scope\":{\n" +
                    "\t\t\t\"project\":{\n" +
                    "\t\t\t\t\"name\": \""+message.getRegion()+"\"\n" +
                    "\t\t\t}\n" +
                    "\t\t}\n" +
                    "\t}\n" +
                    "}";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<String> entity = new HttpEntity<>(extraData, headers);
            ResponseEntity<String> responseEntity = restTemplate.postForEntity(url, entity, String.class);
            HttpHeaders responseHeaders = responseEntity.getHeaders();
            // 获取某个特定的响应头值
            List<String> headerValues = responseHeaders.get("X-Subject-Token");
            if (headerValues != null && !headerValues.isEmpty()) {
                String contentType = headerValues.get(0);
                token=contentType;
                Calendar calendar = Calendar.getInstance();
                calendar.add(Calendar.DAY_OF_YEAR, 1);
                Date oneDayLater = calendar.getTime();
                expirationTime =oneDayLater;
            }
        }
        return token;
    }
//    编写一个controller，实现接收手机号并发送短信操作
//     @ApiOperation(value = "发送短信")
//     @PostMapping("/sendSms")
//     public Result sendSms(@RequestBody IOTDeviceMessage message){
//         String url="https:
//         String token=getToken(message.getCode());
//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(MediaType.APPLICATION_JSON);
//         headers.add("X-Auth-Token",token);
//         String data="{\n" +
//                 "\"endpoint\": \""+message.getPhone()+"\",\n" +
//                 "\"message\": \""+message.getMessage()+"\",\n" +
//                 "\"signature_id\": \""+message.getSignatureId()+"\"\n" +
//                 "}";
//         HttpEntity<String> entity = new HttpEntity<>(data, headers);
//         ResponseEntity<String> responseEntity = restTemplate.postForEntity(url, entity, String.class);
//         if (responseEntity.getStatusCodeValue()==200){
//             return new Result(200,"发送成功");
//         }else {
//             return new Result(500,"发送失败");
//         }
//     }
}

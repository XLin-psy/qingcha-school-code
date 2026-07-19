package com.example.controller;

import com.example.feign.RemoteServiceClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FeignController {
    private final RemoteServiceClient remoteServiceClient;

    public FeignController(RemoteServiceClient remoteServiceClient) {
        this.remoteServiceClient = remoteServiceClient;
    }

    @GetMapping("/feign/quickFail")
    public String feignQuickFail() {
        return remoteServiceClient.callQuickFail();
    }

    @GetMapping("/feign/warmUp")
    public String feignWarmUp() {
        return remoteServiceClient.callWarmUp();
    }

    @GetMapping("/feign/queueing")
    public String feignQueueing() {
        return remoteServiceClient.callQueueing();
    }
}
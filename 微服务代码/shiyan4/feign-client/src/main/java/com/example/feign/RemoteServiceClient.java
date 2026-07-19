package com.example.feign;
import com.example.fallback.RemoteServiceFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "remoteService",
        url = "http://localhost:8081",
        fallback = RemoteServiceFallback.class)
public interface RemoteServiceClient {
    @GetMapping("/quickFail")
    String callQuickFail();

    @GetMapping("/warmUp")
    String callWarmUp();

    @GetMapping("/queueing")
    String callQueueing();
}
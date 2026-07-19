package com.example.fallback;
import com.example.feign.RemoteServiceClient;
import org.springframework.stereotype.Component;

@Component
public class RemoteServiceFallback implements RemoteServiceClient {
    @Override
    public String callQuickFail() {
        return "Feign QuickFail Fallback";
    }

    @Override
    public String callWarmUp() {
        return "Feign WarmUp Fallback";
    }

    @Override
    public String callQueueing() {
        return "Feign Queueing Fallback";
    }
}

package com.example.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FlowController {

    // 快速失败测试端点
    @GetMapping("/quickFail")
    @SentinelResource(value = "quickFail", blockHandler = "blockHandler")
    public String quickFail() {
        return "Quick fail success";
    }

    // WarmUp测试端点
    @GetMapping("/warmUp")
    @SentinelResource(value = "warmUp", blockHandler = "blockHandler")
    public String warmUp() {
        return "Warm up success";
    }

    // 排队等待测试端点
    @GetMapping("/queueing")
    @SentinelResource(value = "queueing", blockHandler = "blockHandler")
    public String queueing() {
        return "Queueing success";
    }

    // 公共Block处理
    public String blockHandler(BlockException ex) {
        return "Request blocked by Sentinel: " + ex.getClass().getSimpleName();
    }
}
package com.example.sentinel.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/flow")
@Slf4j
public class FlowControlController {

    // 直接模式 - 快速失败
    @GetMapping("/direct")
    @SentinelResource(value = "direct", blockHandler = "handleDirectBlock")
    public String direct() {
        log.info("Direct flow control access");
        return "Direct flow control success";
    }

    public String handleDirectBlock(BlockException ex) {
        log.warn("Direct flow control blocked: {}", ex.getClass().getSimpleName());
        return "Direct flow control blocked";
    }

    // Warm Up模式
    @GetMapping("/warmup")
    @SentinelResource(value = "warmup", blockHandler = "handleWarmUpBlock")
    public String warmUp() {
        log.info("Warm Up access");
        return "Warm Up success";
    }

    public String handleWarmUpBlock(BlockException ex) {
        log.warn("Warm Up blocked: {}", ex.getClass().getSimpleName());
        return "Warm Up blocked";
    }

    // 排队等待模式
    @GetMapping("/queue")
    @SentinelResource(value = "queue", blockHandler = "handleQueueBlock")
    public String queue() {
        log.info("Queue access");
        return "Queue success";
    }

    public String handleQueueBlock(BlockException ex) {
        log.warn("Queue blocked: {}", ex.getClass().getSimpleName());
        return "Queue blocked";
    }
}
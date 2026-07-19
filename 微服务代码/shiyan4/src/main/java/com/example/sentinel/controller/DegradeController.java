package com.example.sentinel.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/degrade")
@Slf4j
public class DegradeController {

    // 慢调用比例熔断
    @GetMapping("/slow")
    @SentinelResource(value = "slowRatio", blockHandler = "handleSlowRatioBlock", fallback = "slowRatioFallback")
    public String slowRatio(@RequestParam(required = false) Integer delay) throws InterruptedException {
        int sleepTime = delay != null ? delay : ThreadLocalRandom.current().nextInt(0, 500);
        TimeUnit.MILLISECONDS.sleep(sleepTime);
        log.info("Slow ratio access, sleep {}ms", sleepTime);
        return "Slow ratio success, sleep " + sleepTime + "ms";
    }

    public String handleSlowRatioBlock(BlockException ex) {
        if (ex instanceof DegradeException) {
            log.warn("Slow ratio degraded: {}", ex.getClass().getSimpleName());
            return "Slow ratio degraded";
        }
        log.warn("Slow ratio blocked: {}", ex.getClass().getSimpleName());
        return "Slow ratio blocked";
    }

    public String slowRatioFallback(Integer delay, Throwable t) {
        log.warn("Slow ratio fallback: {}", t.getMessage());
        return "Slow ratio fallback";
    }

    // 异常比例熔断
    @GetMapping("/exception")
    @SentinelResource(value = "exceptionRatio", blockHandler = "handleExceptionRatioBlock", fallback = "exceptionRatioFallback")
    public String exceptionRatio() {
        if (ThreadLocalRandom.current().nextInt(0, 100) > 50) {
            throw new RuntimeException("Random exception");
        }
        log.info("Exception ratio access");
        return "Exception ratio success";
    }

    public String handleExceptionRatioBlock(BlockException ex) {
        if (ex instanceof DegradeException) {
            log.warn("Exception ratio degraded: {}", ex.getClass().getSimpleName());
            return "Exception ratio degraded";
        }
        log.warn("Exception ratio blocked: {}", ex.getClass().getSimpleName());
        return "Exception ratio blocked";
    }

    public String exceptionRatioFallback(Throwable t) {
        log.warn("Exception ratio fallback: {}", t.getMessage());
        return "Exception ratio fallback";
    }

    // 异常数熔断
    @GetMapping("/count")
    @SentinelResource(value = "exceptionCount", blockHandler = "handleExceptionCountBlock", fallback = "exceptionCountFallback")
    public String exceptionCount() {
        if (ThreadLocalRandom.current().nextInt(0, 100) > 70) {
            throw new RuntimeException("Random exception");
        }
        log.info("Exception count access");
        return "Exception count success";
    }

    public String handleExceptionCountBlock(BlockException ex) {
        if (ex instanceof DegradeException) {
            log.warn("Exception count degraded: {}", ex.getClass().getSimpleName());
            return "Exception count degraded";
        }
        log.warn("Exception count blocked: {}", ex.getClass().getSimpleName());
        return "Exception count blocked";
    }

    public String exceptionCountFallback(Throwable t) {
        log.warn("Exception count fallback: {}", t.getMessage());
        return "Exception count fallback";
    }
}
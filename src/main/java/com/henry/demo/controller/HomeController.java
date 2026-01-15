package com.henry.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/home")
public class HomeController {

    @GetMapping("/a")
    public String hello() {
        return "你好";
    }
    @GetMapping("/b")
    public String goodbay() {
        return "再见";
    }
    @GetMapping("/food")
    public String food() {
        // 可以在这里做一些简单的逻辑，比如获取当前时间
        LocalDateTime now = LocalDateTime.now();
        return "欢迎来到食物页面！当前时间：" + now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

}


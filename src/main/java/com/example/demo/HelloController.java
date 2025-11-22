package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String sayHello() {
        return "Привет, мир! Идёт медведь, видит - машина горит. Сел в неё и сгорел.";
    }

    @GetMapping("/")
    public String home() {
        return "Собрались как-то анархист, минархсит и радикальный капиталист, но прозвенел звонок и пришлось разбежаться по разным частям школы.";
    }

    @GetMapping("/info")
    public String getInfo() {
        return "Дэвид Боуи клеит обоуи.";
    }
}

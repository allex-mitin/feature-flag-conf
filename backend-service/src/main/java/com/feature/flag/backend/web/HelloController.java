package com.feature.flag.backend.web;

import com.feature.flag.backend.service.HelloService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class HelloController {

    private final HelloService helloService;

    @SneakyThrows
    @GetMapping("/hello")
    public String getHello() {
        return helloService.getMessage();
    }
}

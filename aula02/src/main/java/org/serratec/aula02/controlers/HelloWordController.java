package org.serratec.aula02.controlers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class HelloWordController{

    @GetMapping
    public String helloWolrd(){
        return "Hello World!";
    }

    @GetMapping("/msg")
    public String msg(){
        return "oi";
    }

    @GetMapping("/maiuscula")
    public String maiuscula(@RequestParam String valor){
        return valor.toUpperCase();
    }
}
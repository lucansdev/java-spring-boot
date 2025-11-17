package com.example.exerciciossb.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/metodos")
public class MetodosHttpsController {

    @GetMapping
    public String get(){
        return "Requisao GET";
    }

    @PostMapping
    public String post(){
        return "Requisao POST";
    }

    @PutMapping
    public String put(){
        return "Requisao PUT";
    }

    @PatchMapping
    public String patch(){
        return "Requisao PATCH";
    }

    @DeleteMapping
    public String delete(){
        return "Requisao DELETE";
    }
}

package com.example.exerciciossb.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {

    @GetMapping("/somar/{v1}/{v2}")
    public double somar(@PathVariable double v1, @PathVariable double v2){
        return v1 + v2;
    }

    @GetMapping("/subtrair")
    public double subtrair(@RequestParam(name="v1") double v1, @RequestParam(name="v2") double v2){
        return v1 - v2;
    }

}

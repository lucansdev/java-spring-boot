package com.example.exerciciossb.controllers;

import com.example.exerciciossb.model.entities.Cliente;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @GetMapping(path = "/qualquer")
    public Cliente obterCliente(){
        return new Cliente(28,"pedro","123.456.789-00");
    }

    @GetMapping("/{id}")
    public Cliente obterClientePorId1( @PathVariable int id){
        return new Cliente(id,"maria","987.654.321-00");
    }


    @GetMapping
    public Cliente obterClientePorId2( @RequestParam(name="id") int id){
        return new Cliente(id,"joao augusto","111.222.333-00");
    }


}

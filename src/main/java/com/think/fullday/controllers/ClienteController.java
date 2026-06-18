package com.think.fullday.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
public class ClienteController {


    @GetMapping("/clientes")
    public String getClientes() {
        return "Lista de clientes";
    }

}

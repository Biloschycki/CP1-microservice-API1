package com.br.fiap.CP1_microservice_API1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("Veiculos")
public class ConcessionariaController {
    @GetMapping("Carros")
    public String buscarVeiculo(){
        return "T-Cross";
    }
}

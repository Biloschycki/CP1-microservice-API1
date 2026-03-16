package com.br.fiap.CP1_microservice_API1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

@RestController
@RequestMapping("Pacientes")
public class ConsultorioVeterinarioController {
    @GetMapping("Caninos")
    public String chamarCaninos(){
        return "Cachorro";
    }

     @GetMapping("Felinos")
    public String chamarFelinos(){
        return "Gato";
    }

}

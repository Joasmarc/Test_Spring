package com.tecnojool.primeraapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/apisaludos")
public class Primercontrolador {

    @GetMapping("/hola/{nombre}/{edad}")
    public String holaMundo(@PathVariable String nombre, @PathVariable int edad){
        return "Hola " + nombre + " Se que tienes " + edad + " años";
    }

}

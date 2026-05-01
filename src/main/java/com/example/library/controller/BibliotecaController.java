package com.example.library.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/biblioteca")
public class BibliotecaController {

    @GetMapping("/info")
    public String info() {
        return "Sistema Digital de Biblioteca Escolar";
    }
}
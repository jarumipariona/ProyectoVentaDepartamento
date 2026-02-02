package com.example.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/contratos")
public class ContratoController {
    @GetMapping("")
    public String contratos(Model model) {
        // Aquí puedes agregar lógica para mostrar contratos, documentos, etc.
        return "contratos";
    }
}

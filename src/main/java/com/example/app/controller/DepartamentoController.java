package com.example.app.controller;

import com.example.app.service.DepartamentoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DepartamentoController {
    private final DepartamentoService departamentoService;

    public DepartamentoController(DepartamentoService departamentoService) {
        this.departamentoService = departamentoService;
    }

    @GetMapping("/departamentos")
    public String listarDepartamentos(@RequestParam(required = false) String estado,
                                      @RequestParam(required = false) String filtro,
                                      Model model) {
        model.addAttribute("departamentos", departamentoService.filtrarPorEstadoYFiltro(estado, filtro));
        model.addAttribute("estadoFiltro", estado);
        model.addAttribute("filtroSeleccionado", filtro);
        return "departamentos";
    }

    @GetMapping("/departamentos/separar/{id}")
    public String separarDepartamento(@PathVariable Long id) {
        departamentoService.separarDepartamento(id);
        return "redirect:/departamentos";
    }

    @GetMapping("/departamentos/liberar/{id}")
    public String liberarDepartamento(@PathVariable Long id) {
        departamentoService.liberarDepartamento(id);
        return "redirect:/departamentos";
    }
}

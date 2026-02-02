package com.example.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    @GetMapping("/")
    public String dashboard(Model model) {
        // Datos de ejemplo para el dashboard
        model.addAttribute("ventasMes", 450000);
        model.addAttribute("departamentosDisponibles", 12);
        model.addAttribute("clientesActivos", 24);
        // Agenda y notificaciones pueden ser listas vacías o de ejemplo
        return "dashboard";
    }
}

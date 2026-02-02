
package com.example.app.controller;

import com.example.app.model.VisitaTarea;
import com.example.app.model.Cliente;
import com.example.app.model.Departamento;
import com.example.app.service.VisitaTareaService;
import com.example.app.service.ClienteService;
import com.example.app.service.DepartamentoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Controller
@RequestMapping("/agenda")
public class VisitaTareaController {
    private final VisitaTareaService visitaTareaService;
    private final ClienteService clienteService;
    private final DepartamentoService departamentoService;

    public VisitaTareaController(VisitaTareaService visitaTareaService, ClienteService clienteService, DepartamentoService departamentoService) {
        this.visitaTareaService = visitaTareaService;
        this.clienteService = clienteService;
        this.departamentoService = departamentoService;
    }

    @GetMapping("")
    public String listarAgenda(@RequestParam(required = false) String estado,
                               @RequestParam(required = false) String tipo,
                               @RequestParam(required = false) Long clienteId,
                               @RequestParam(required = false) Long departamentoId,
                               @RequestParam(required = false) String desde,
                               @RequestParam(required = false) String hasta,
                               Model model) {
        // Filtros por estado y tipo (existente)
        model.addAttribute("estadoFiltro", estado);
        model.addAttribute("tipoFiltro", tipo);
        model.addAttribute("clienteIdFiltro", clienteId);
        model.addAttribute("departamentoIdFiltro", departamentoId);
        model.addAttribute("desdeFiltro", desde);
        model.addAttribute("hastaFiltro", hasta);
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("departamentos", departamentoService.listarTodos());

        // Filtro avanzado
        LocalDateTime desdeDT = null;
        LocalDateTime hastaDT = null;
        try {
            if (desde != null && !desde.isEmpty()) {
                desdeDT = LocalDate.parse(desde).atStartOfDay();
            }
            if (hasta != null && !hasta.isEmpty()) {
                hastaDT = LocalDate.parse(hasta).atTime(LocalTime.MAX);
            }
        } catch (Exception e) { /* ignorar error de parseo */ }

        if (clienteId != null || departamentoId != null || (desdeDT != null && hastaDT != null)) {
            model.addAttribute("visitasTareas", visitaTareaService.filtrarAvanzado(clienteId, departamentoId, desdeDT, hastaDT));
        } else {
            model.addAttribute("visitasTareas", visitaTareaService.filtrarPorEstadoYTipo(estado, tipo));
        }
        return "agenda";
    }

    @GetMapping("/nueva")
    public String mostrarFormularioNueva(Model model) {
        model.addAttribute("visitaTarea", new VisitaTarea());
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("departamentos", departamentoService.listarTodos());
        return "agenda_form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute VisitaTarea visitaTarea) {
        visitaTareaService.guardar(visitaTarea);
        return "redirect:/agenda";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        visitaTareaService.eliminar(id);
        return "redirect:/agenda";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        VisitaTarea visitaTarea = visitaTareaService.buscarPorId(id);
        if (visitaTarea == null) {
            return "redirect:/agenda";
        }
        model.addAttribute("visitaTarea", visitaTarea);
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("departamentos", departamentoService.listarTodos());
        return "agenda_form";
    }
}

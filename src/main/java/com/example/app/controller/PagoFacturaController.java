package com.example.app.controller;

import com.example.app.model.PagoFactura;
import com.example.app.service.PagoFacturaService;
import com.example.app.service.ClienteService;
import com.example.app.service.DepartamentoService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
@RequestMapping("/pagos")
public class PagoFacturaController {
    private final PagoFacturaService pagoFacturaService;
    private final ClienteService clienteService;
    private final DepartamentoService departamentoService;

    @Value("${pagos.comprobantes.dir:comprobantes}")
    private String comprobantesDir;

    public PagoFacturaController(PagoFacturaService pagoFacturaService, ClienteService clienteService, DepartamentoService departamentoService) {
        this.pagoFacturaService = pagoFacturaService;
        this.clienteService = clienteService;
        this.departamentoService = departamentoService;
    }

    @GetMapping("")
    public String listarPagos(Model model) {
        model.addAttribute("pagos", pagoFacturaService.listarTodos());
        return "pagos";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("pagoFactura", new PagoFactura());
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("departamentos", departamentoService.listarTodos());
        return "pago_form";
    }

    @PostMapping("/guardar")
    public String guardarPago(@ModelAttribute PagoFactura pagoFactura, @RequestParam("comprobanteFile") MultipartFile comprobanteFile) throws IOException {
        if (comprobanteFile != null && !comprobanteFile.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + comprobanteFile.getOriginalFilename();
            Path uploadPath = Paths.get(comprobantesDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            Path filePath = uploadPath.resolve(fileName);
            comprobanteFile.transferTo(filePath);
            pagoFactura.setComprobanteUrl("/" + comprobantesDir + "/" + fileName);
        }
        pagoFacturaService.guardar(pagoFactura);
        return "redirect:/pagos";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        PagoFactura pagoFactura = pagoFacturaService.buscarPorId(id);
        if (pagoFactura == null) {
            return "redirect:/pagos";
        }
        model.addAttribute("pagoFactura", pagoFactura);
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("departamentos", departamentoService.listarTodos());
        return "pago_form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarPago(@PathVariable Long id) {
        pagoFacturaService.eliminar(id);
        return "redirect:/pagos";
    }
}

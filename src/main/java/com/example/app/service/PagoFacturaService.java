package com.example.app.service;

import com.example.app.model.PagoFactura;
import com.example.app.repository.PagoFacturaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoFacturaService {
    private final PagoFacturaRepository pagoFacturaRepository;

    public PagoFacturaService(PagoFacturaRepository pagoFacturaRepository) {
        this.pagoFacturaRepository = pagoFacturaRepository;
    }

    public List<PagoFactura> listarTodos() {
        return pagoFacturaRepository.findAll();
    }

    public PagoFactura guardar(PagoFactura pagoFactura) {
        return pagoFacturaRepository.save(pagoFactura);
    }

    public PagoFactura buscarPorId(Long id) {
        return pagoFacturaRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        pagoFacturaRepository.deleteById(id);
    }
}

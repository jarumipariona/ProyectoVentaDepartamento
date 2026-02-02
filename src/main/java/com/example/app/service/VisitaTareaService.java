
package com.example.app.service;

import com.example.app.model.VisitaTarea;
import com.example.app.repository.VisitaTareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.time.LocalDateTime;

@Service
public class VisitaTareaService {
    private final VisitaTareaRepository visitaTareaRepository;

    public VisitaTareaService(VisitaTareaRepository visitaTareaRepository) {
        this.visitaTareaRepository = visitaTareaRepository;
    }

    public List<VisitaTarea> listarTodas() {
        return visitaTareaRepository.findAll();
    }

    public VisitaTarea guardar(VisitaTarea visitaTarea) {
        return visitaTareaRepository.save(visitaTarea);
    }

    public VisitaTarea buscarPorId(Long id) {
        return visitaTareaRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        visitaTareaRepository.deleteById(id);
    }

    public List<VisitaTarea> filtrarAvanzado(Long clienteId, Long departamentoId, LocalDateTime desde, LocalDateTime hasta) {
        if (clienteId != null && departamentoId != null && desde != null && hasta != null) {
            return visitaTareaRepository.findByClienteIdAndDepartamentoIdAndFechaHoraBetween(clienteId, departamentoId, desde, hasta);
        } else if (clienteId != null && departamentoId != null) {
            return visitaTareaRepository.findByClienteIdAndDepartamentoId(clienteId, departamentoId);
        } else if (clienteId != null && desde != null && hasta != null) {
            return visitaTareaRepository.findByClienteIdAndFechaHoraBetween(clienteId, desde, hasta);
        } else if (departamentoId != null && desde != null && hasta != null) {
            return visitaTareaRepository.findByDepartamentoIdAndFechaHoraBetween(departamentoId, desde, hasta);
        } else if (clienteId != null) {
            return visitaTareaRepository.findByClienteId(clienteId);
        } else if (departamentoId != null) {
            return visitaTareaRepository.findByDepartamentoId(departamentoId);
        } else if (desde != null && hasta != null) {
            return visitaTareaRepository.findByFechaHoraBetween(desde, hasta);
        } else {
            return visitaTareaRepository.findAll();
        }
    }

    public List<VisitaTarea> filtrarPorEstadoYTipo(String estado, String tipo) {
        if ((estado == null || estado.isEmpty()) && (tipo == null || tipo.isEmpty())) {
            return visitaTareaRepository.findAll();
        }
        if (estado != null && !estado.isEmpty() && (tipo == null || tipo.isEmpty())) {
            return visitaTareaRepository.findByEstado(estado);
        }
        if ((estado == null || estado.isEmpty()) && tipo != null && !tipo.isEmpty()) {
            return visitaTareaRepository.findByTipo(tipo);
        }
        return visitaTareaRepository.findByEstadoAndTipo(estado, tipo);
    }
}

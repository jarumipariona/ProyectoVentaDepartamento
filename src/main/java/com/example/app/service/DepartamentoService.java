package com.example.app.service;

import com.example.app.model.Departamento;
import com.example.app.repository.DepartamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartamentoService {
    private final DepartamentoRepository departamentoRepository;

    public DepartamentoService(DepartamentoRepository departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }

    public List<Departamento> listarTodos() {
        return departamentoRepository.findAll();
    }

    public List<Departamento> filtrarPorEstadoYFiltro(String estado, String filtro) {
        if ((filtro == null || filtro.isEmpty()) && (estado == null || estado.isEmpty())) {
            return departamentoRepository.findAll();
        }
        if (estado != null && !estado.isEmpty() && (filtro == null || filtro.isEmpty())) {
            return departamentoRepository.findByEstado(estado);
        }
        if (filtro != null && !filtro.isEmpty()) {
            // Si el filtro es un número (ej: "1 dormitorio", "2 dormitorios", etc.)
            if (filtro.matches("\\d+ dormitorio[s]?$")) {
                if (estado != null && !estado.isEmpty()) {
                    return departamentoRepository.findByEstadoAndDormitorio(estado, filtro);
                } else {
                    return departamentoRepository.findByDormitorio(filtro);
                }
            } else {
                // Si el filtro es un tipo (ej: "Dúplex", "Penthouse", etc.)
                if (estado != null && !estado.isEmpty()) {
                    return departamentoRepository.findByEstadoAndTipo(estado, filtro);
                } else {
                    return departamentoRepository.findByTipo(filtro);
                }
            }
        }
        return departamentoRepository.findAll();
    }

    public Departamento buscarPorId(Long id) {
        return departamentoRepository.findById(id).orElse(null);
    }

    public Departamento guardar(Departamento departamento) {
        return departamentoRepository.save(departamento);
    }

    public void liberarDepartamento(Long id) {
        Departamento dpto = buscarPorId(id);
        if (dpto != null && "SEPARADO".equals(dpto.getEstado())) {
            dpto.setEstado("DISPONIBLE");
            departamentoRepository.save(dpto);
        }
    }

    public void separarDepartamento(Long id) {
        Departamento dpto = buscarPorId(id);
        if (dpto != null && "DISPONIBLE".equals(dpto.getEstado())) {
            dpto.setEstado("SEPARADO");
            departamentoRepository.save(dpto);
        }
    }
}

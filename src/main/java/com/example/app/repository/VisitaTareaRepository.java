package com.example.app.repository;

import com.example.app.model.VisitaTarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.time.LocalDateTime;

public interface VisitaTareaRepository extends JpaRepository<VisitaTarea, Long> {
    List<VisitaTarea> findByClienteId(Long clienteId);
    List<VisitaTarea> findByDepartamentoId(Long departamentoId);
    List<VisitaTarea> findByFechaHoraBetween(LocalDateTime desde, LocalDateTime hasta);
    List<VisitaTarea> findByClienteIdAndDepartamentoId(Long clienteId, Long departamentoId);
    List<VisitaTarea> findByClienteIdAndFechaHoraBetween(Long clienteId, LocalDateTime desde, LocalDateTime hasta);
    List<VisitaTarea> findByDepartamentoIdAndFechaHoraBetween(Long departamentoId, LocalDateTime desde, LocalDateTime hasta);
    List<VisitaTarea> findByClienteIdAndDepartamentoIdAndFechaHoraBetween(Long clienteId, Long departamentoId, LocalDateTime desde, LocalDateTime hasta);
    List<VisitaTarea> findByEstado(String estado);
    List<VisitaTarea> findByTipo(String tipo);
    List<VisitaTarea> findByEstadoAndTipo(String estado, String tipo);
}

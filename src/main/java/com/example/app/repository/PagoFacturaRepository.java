package com.example.app.repository;

import com.example.app.model.PagoFactura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PagoFacturaRepository extends JpaRepository<PagoFactura, Long> {
    List<PagoFactura> findByClienteId(Long clienteId);
    List<PagoFactura> findByDepartamentoId(Long departamentoId);
    List<PagoFactura> findByEstado(String estado);
    List<PagoFactura> findByTipo(String tipo);
}

package com.example.app.repository;

import com.example.app.model.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {
	List<Departamento> findByEstado(String estado);
	List<Departamento> findByDormitorio(String dormitorio);
	List<Departamento> findByTipo(String tipo);
	List<Departamento> findByEstadoAndDormitorio(String estado, String dormitorio);
	List<Departamento> findByEstadoAndTipo(String estado, String tipo);
}

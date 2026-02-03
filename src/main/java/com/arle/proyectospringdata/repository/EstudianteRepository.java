package com.arle.proyectospringdata.repository;

import com.arle.proyectospringdata.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    List<Estudiante> findByAsignaturaId(Long asignaturaId);
}

package com.arle.proyectospringdata.controller;

import com.arle.proyectospringdata.dto.EstudianteResponse;
import com.arle.proyectospringdata.service.EstudianteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/asignaturas")
public class AsignaturaEstudianteController {

    private final EstudianteService estudianteService;

    public AsignaturaEstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping("/{asignaturaId}/estudiantes")
    public List<EstudianteResponse> listarPorAsignatura(@PathVariable Long asignaturaId) {
        return estudianteService.listarPorAsignatura(asignaturaId);
    }
}

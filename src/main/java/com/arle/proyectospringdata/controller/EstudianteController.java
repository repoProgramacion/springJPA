package com.arle.proyectospringdata.controller;

import com.arle.proyectospringdata.dto.CambioAsignaturaRequest;
import com.arle.proyectospringdata.dto.EstudianteRequest;
import com.arle.proyectospringdata.dto.EstudianteResponse;
import com.arle.proyectospringdata.dto.EstudianteUpdateRequest;
import com.arle.proyectospringdata.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @PostMapping
    public ResponseEntity<EstudianteResponse> crear(@Valid @RequestBody EstudianteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(estudianteService.crear(request));
    }

    @GetMapping
    public List<EstudianteResponse> listar() {
        return estudianteService.listar();
    }

    @GetMapping("/{id}")
    public EstudianteResponse obtener(@PathVariable Long id) {
        return estudianteService.obtener(id);
    }

    @PutMapping("/{id}")
    public EstudianteResponse actualizar(@PathVariable Long id, @Valid @RequestBody EstudianteUpdateRequest request) {
        return estudianteService.actualizar(id, request);
    }

    @PatchMapping("/{id}/asignatura")
    public EstudianteResponse cambiarAsignatura(@PathVariable Long id, @Valid @RequestBody CambioAsignaturaRequest request) {
        return estudianteService.cambiarAsignatura(id, request);
    }
}

package com.arle.proyectospringdata.controller;

import com.arle.proyectospringdata.dto.AsignaturaRequest;
import com.arle.proyectospringdata.dto.AsignaturaResponse;
import com.arle.proyectospringdata.service.AsignaturaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/asignaturas")
public class AsignaturaController {

    private final AsignaturaService asignaturaService;

    public AsignaturaController(AsignaturaService asignaturaService) {
        this.asignaturaService = asignaturaService;
    }

    @PostMapping
    public ResponseEntity<AsignaturaResponse> crear(@Valid @RequestBody AsignaturaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(asignaturaService.crear(request));
    }

    @GetMapping
    public List<AsignaturaResponse> listar() {
        return asignaturaService.listar();
    }

    @GetMapping("/{id}")
    public AsignaturaResponse obtener(@PathVariable Long id) {
        return asignaturaService.obtener(id);
    }

    @PutMapping("/{id}")
    public AsignaturaResponse actualizar(@PathVariable Long id, @Valid @RequestBody AsignaturaRequest request) {
        return asignaturaService.actualizar(id, request);
    }
}

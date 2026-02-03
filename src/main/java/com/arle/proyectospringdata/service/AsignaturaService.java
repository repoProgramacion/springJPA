package com.arle.proyectospringdata.service;

import com.arle.proyectospringdata.dto.AsignaturaRequest;
import com.arle.proyectospringdata.dto.AsignaturaResponse;
import com.arle.proyectospringdata.exception.ResourceNotFoundException;
import com.arle.proyectospringdata.model.Asignatura;
import com.arle.proyectospringdata.repository.AsignaturaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AsignaturaService {

    private final AsignaturaRepository asignaturaRepository;

    public AsignaturaService(AsignaturaRepository asignaturaRepository) {
        this.asignaturaRepository = asignaturaRepository;
    }

    public AsignaturaResponse crear(AsignaturaRequest request) {
        Asignatura asignatura = new Asignatura(request.getNombre(), request.getCodigo());
        return toResponse(asignaturaRepository.save(asignatura));
    }

    public List<AsignaturaResponse> listar() {
        return asignaturaRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public AsignaturaResponse obtener(Long id) {
        Asignatura asignatura = buscarPorId(id);
        return toResponse(asignatura);
    }

    public AsignaturaResponse actualizar(Long id, AsignaturaRequest request) {
        Asignatura asignatura = buscarPorId(id);
        asignatura.setNombre(request.getNombre());
        asignatura.setCodigo(request.getCodigo());
        return toResponse(asignaturaRepository.save(asignatura));
    }

    public Asignatura buscarPorId(Long id) {
        return asignaturaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asignatura no encontrada: " + id));
    }

    private AsignaturaResponse toResponse(Asignatura asignatura) {
        return new AsignaturaResponse(asignatura.getId(), asignatura.getNombre(), asignatura.getCodigo());
    }
}

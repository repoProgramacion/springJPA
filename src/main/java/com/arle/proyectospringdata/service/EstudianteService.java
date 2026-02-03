package com.arle.proyectospringdata.service;

import com.arle.proyectospringdata.dto.AsignaturaResponse;
import com.arle.proyectospringdata.dto.CambioAsignaturaRequest;
import com.arle.proyectospringdata.dto.EstudianteRequest;
import com.arle.proyectospringdata.dto.EstudianteResponse;
import com.arle.proyectospringdata.dto.EstudianteUpdateRequest;
import com.arle.proyectospringdata.exception.ResourceNotFoundException;
import com.arle.proyectospringdata.model.Asignatura;
import com.arle.proyectospringdata.model.Estudiante;
import com.arle.proyectospringdata.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final AsignaturaService asignaturaService;

    public EstudianteService(EstudianteRepository estudianteRepository, AsignaturaService asignaturaService) {
        this.estudianteRepository = estudianteRepository;
        this.asignaturaService = asignaturaService;
    }

    public EstudianteResponse crear(EstudianteRequest request) {
        Asignatura asignatura = asignaturaService.buscarPorId(request.getAsignaturaId());
        Estudiante estudiante = new Estudiante(
                request.getNombre(),
                request.getApellido(),
                request.getEmail(),
                request.getFechaNacimiento(),
                asignatura
        );
        return toResponse(estudianteRepository.save(estudiante));
    }

    public List<EstudianteResponse> listar() {
        return estudianteRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public EstudianteResponse obtener(Long id) {
        return toResponse(buscarPorId(id));
    }

    public List<EstudianteResponse> listarPorAsignatura(Long asignaturaId) {
        return estudianteRepository.findByAsignaturaId(asignaturaId).stream()
                .map(this::toResponse)
                .toList();
    }

    public EstudianteResponse actualizar(Long id, EstudianteUpdateRequest request) {
        Estudiante estudiante = buscarPorId(id);
        Asignatura asignatura = asignaturaService.buscarPorId(request.getAsignaturaId());
        estudiante.setNombre(request.getNombre());
        estudiante.setApellido(request.getApellido());
        estudiante.setEmail(request.getEmail());
        estudiante.setFechaNacimiento(request.getFechaNacimiento());
        estudiante.setAsignatura(asignatura);
        return toResponse(estudianteRepository.save(estudiante));
    }

    public EstudianteResponse cambiarAsignatura(Long id, CambioAsignaturaRequest request) {
        Estudiante estudiante = buscarPorId(id);
        Asignatura asignatura = asignaturaService.buscarPorId(request.getAsignaturaId());
        estudiante.setAsignatura(asignatura);
        return toResponse(estudianteRepository.save(estudiante));
    }

    private Estudiante buscarPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado: " + id));
    }

    private EstudianteResponse toResponse(Estudiante estudiante) {
        Asignatura asignatura = estudiante.getAsignatura();
        AsignaturaResponse asignaturaResponse = new AsignaturaResponse(
                asignatura.getId(),
                asignatura.getNombre(),
                asignatura.getCodigo()
        );
        return new EstudianteResponse(
                estudiante.getId(),
                estudiante.getNombre(),
                estudiante.getApellido(),
                estudiante.getEmail(),
                estudiante.getFechaNacimiento(),
                asignaturaResponse
        );
    }
}

package com.arle.proyectospringdata.dto;

import java.time.LocalDate;

public class EstudianteResponse {

    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private LocalDate fechaNacimiento;
    private AsignaturaResponse asignatura;

    public EstudianteResponse() {
    }

    public EstudianteResponse(Long id, String nombre, String apellido, String email, LocalDate fechaNacimiento, AsignaturaResponse asignatura) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
        this.asignatura = asignatura;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public AsignaturaResponse getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(AsignaturaResponse asignatura) {
        this.asignatura = asignatura;
    }
}

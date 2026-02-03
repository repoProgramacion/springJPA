package com.arle.proyectospringdata.dto;

import jakarta.validation.constraints.NotNull;

public class CambioAsignaturaRequest {

    @NotNull
    private Long asignaturaId;

    public Long getAsignaturaId() {
        return asignaturaId;
    }

    public void setAsignaturaId(Long asignaturaId) {
        this.asignaturaId = asignaturaId;
    }
}

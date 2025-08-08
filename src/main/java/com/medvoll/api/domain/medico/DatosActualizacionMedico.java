package com.medvoll.api.domain.medico;

import com.medvoll.api.domain.direccion.DatosDireccion;

import jakarta.validation.constraints.NotNull;

public record DatosActualizacionMedico(
    @NotNull Long id,
    String nombre,
    String telefono,
    DatosDireccion direccion
    ) {



}

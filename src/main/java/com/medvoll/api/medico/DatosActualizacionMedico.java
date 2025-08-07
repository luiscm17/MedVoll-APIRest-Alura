package com.medvoll.api.medico;

import com.medvoll.api.direccion.DatosDireccion;

import jakarta.validation.constraints.NotNull;

public record DatosActualizacionMedico(
    @NotNull Long id,
    String nombre,
    String telefono,
    DatosDireccion direccion
    ) {



}

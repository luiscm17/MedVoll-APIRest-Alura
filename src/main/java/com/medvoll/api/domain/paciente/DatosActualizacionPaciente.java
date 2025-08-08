package com.medvoll.api.domain.paciente;

import com.medvoll.api.domain.direccion.DatosDireccion;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record DatosActualizacionPaciente(

    @NotNull Long id,
    String nombre,
    String telefono,
    @Valid DatosDireccion direccion
    
    ) {
}

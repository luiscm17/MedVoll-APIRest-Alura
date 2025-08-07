package com.medvoll.api.medico;

import com.medvoll.api.direccion.DatosDireccion;

public record DatosRegistroMedico(
    String nombre,
    String email,
    String documento,
    Especialidad especialidad,
    DatosDireccion direccion
) {

}

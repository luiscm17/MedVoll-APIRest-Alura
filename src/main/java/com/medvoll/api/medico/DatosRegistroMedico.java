package com.medvoll.api.medico;

import com.medvoll.api.direccion.DatosDireccion;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record DatosRegistroMedico(
    @NotBlank String nombre,
    @NotBlank @Email String email,
    @NotBlank String telefono,
    @NotBlank @Pattern(regexp = "\\d{7,12}") String documento,
    @NotNull Especialidad especialidad,
    @NotNull @Valid DatosDireccion direccion
) {

}

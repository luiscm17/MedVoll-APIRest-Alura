package com.medvoll.api.direccion;

public record DatosDireccion(
    String calle,
    String numero,
    String complemento,
    String barrio,
    String ciudad,
    String codigoPostal,
    String estado
) {

}

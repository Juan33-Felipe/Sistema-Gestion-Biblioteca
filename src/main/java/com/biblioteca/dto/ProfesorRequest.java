package com.biblioteca.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ProfesorRequest extends UsuarioRequest {

    private String codigoProfesor;
    private String facultad;

    public ProfesorRequest(String nombre, String correo,
                           String codigoProfesor, String facultad) {
        super(nombre, correo, "Profesor");
        this.codigoProfesor = codigoProfesor;
        this.facultad = facultad;
    }
}

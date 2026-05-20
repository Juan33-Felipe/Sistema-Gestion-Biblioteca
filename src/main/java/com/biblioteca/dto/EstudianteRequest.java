package com.biblioteca.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EstudianteRequest extends UsuarioRequest {

    private String codigoEstudiante;
    private String programa;

    public EstudianteRequest(String nombre, String correo,
                             String codigoEstudiante, String programa) {
        super(nombre, correo, "Estudiante");
        this.codigoEstudiante = codigoEstudiante;
        this.programa = programa;
    }
}

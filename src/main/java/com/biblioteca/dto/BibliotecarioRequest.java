package com.biblioteca.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class BibliotecarioRequest extends UsuarioRequest {

    private String codigoEmpleado;
    private String turno;

    public BibliotecarioRequest(String nombre, String correo,
                                String codigoEmpleado, String turno) {
        super(nombre, correo, "Bibliotecario");
        this.codigoEmpleado = codigoEmpleado;
        this.turno = turno;
    }
}

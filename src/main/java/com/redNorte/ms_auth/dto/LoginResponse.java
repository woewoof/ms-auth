package com.redNorte.ms_auth.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

    private Long usuarioId;
    private String username;
    private String nombre;
    private Rol rol;
    private Long pacienteId;
}

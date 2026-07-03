package com.redNorte.ms_auth.service.impl;

import com.redNorte.ms_auth.dto.LoginRequest;
import com.redNorte.ms_auth.dto.LoginResponse;
import com.redNorte.ms_auth.dto.RegistroRequest;
import com.redNorte.ms_auth.dto.Rol;
import com.redNorte.ms_auth.exception.CredencialesInvalidasException;
import com.redNorte.ms_auth.model.Usuario;
import com.redNorte.ms_auth.repository.UsuarioRepository;
import com.redNorte.ms_auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public LoginResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new CredencialesInvalidasException("Usuario o contrasena incorrectos"));

        if (!usuario.getPassword().equals(request.getPassword())) {
            throw new CredencialesInvalidasException("Usuario o contrasena incorrectos");
        }

        return mapearAResponse(usuario);
    }

    @Override
    @Transactional
    public LoginResponse registrar(RegistroRequest request) {
        if (usuarioRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Ese nombre de usuario ya esta en uso");
        }

        if (request.getRol() == Rol.PACIENTE && request.getPacienteId() == null) {
            throw new IllegalArgumentException("Un usuario PACIENTE necesita un pacienteId asociado");
        }

        Usuario usuario = Usuario.builder()
                .username(request.getUsername())
                .password(request.getPassword())
                .nombre(request.getNombre())
                .rol(request.getRol())
                .pacienteId(request.getPacienteId())
                .build();

        return mapearAResponse(usuarioRepository.save(usuario));
    }

    private LoginResponse mapearAResponse(Usuario usuario) {
        return LoginResponse.builder()
                .usuarioId(usuario.getId())
                .username(usuario.getUsername())
                .nombre(usuario.getNombre())
                .rol(usuario.getRol())
                .pacienteId(usuario.getPacienteId())
                .build();
    }
}

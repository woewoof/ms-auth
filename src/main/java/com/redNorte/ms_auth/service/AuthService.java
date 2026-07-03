package com.redNorte.ms_auth.service;

import com.redNorte.ms_auth.dto.LoginRequest;
import com.redNorte.ms_auth.dto.LoginResponse;
import com.redNorte.ms_auth.dto.RegistroRequest;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    LoginResponse registrar(RegistroRequest request);
}

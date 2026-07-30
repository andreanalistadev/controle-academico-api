package com.exemplo.academico.dto;

import java.time.Instant;

public record LoginResponse(String token, String tipo, Instant expiraEm, UsuarioAuthDto usuario) {}

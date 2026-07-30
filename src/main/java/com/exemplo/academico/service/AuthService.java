package com.exemplo.academico.service;

import com.exemplo.academico.dto.*;
import com.exemplo.academico.entity.Usuario;
import com.exemplo.academico.repository.UsuarioRepository;
import org.springframework.security.authentication.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
	private final AuthenticationManager authenticationManager;
	private final UsuarioRepository usuarios;
	private final JwtService jwt;

	public AuthService(AuthenticationManager authenticationManager, UsuarioRepository usuarios, JwtService jwt) {
		this.authenticationManager = authenticationManager;
		this.usuarios = usuarios;
		this.jwt = jwt;
	}

	@Transactional(readOnly = true)
	public LoginResponse login(LoginRequest request) {
		String email = request.email().trim().toLowerCase();
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, request.senha()));
		Usuario usuario = usuarios.findByEmailIgnoreCase(email).orElseThrow();
		JwtService.TokenGerado token = jwt.gerar(usuario, request.lembrar());
		return new LoginResponse(token.token(), "Bearer", token.expiraEm(),
				new UsuarioAuthDto(usuario.getId(), usuario.getNome(), usuario.getEmail(), usuario.getPerfil().name()));
	}

	@Transactional(readOnly = true)
	public UsuarioAuthDto atual(String email) {
		Usuario u = usuarios.findByEmailIgnoreCase(email).orElseThrow();
		return new UsuarioAuthDto(u.getId(), u.getNome(), u.getEmail(), u.getPerfil().name());
	}
}

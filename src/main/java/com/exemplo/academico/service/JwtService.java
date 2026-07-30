package com.exemplo.academico.service;

import com.exemplo.academico.entity.Usuario;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.util.Date;

@Service
public class JwtService {
    private final SecretKey key;
    private final Duration duracao;
    private final Duration duracaoLembrar;

    public JwtService(@Value("${app.jwt.secret}") String secret,
                      @Value("${app.jwt.expiration:PT8H}") Duration duracao,
                      @Value("${app.jwt.remember-expiration:P30D}") Duration duracaoLembrar) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.duracao = duracao;
        this.duracaoLembrar = duracaoLembrar;
    }

    public TokenGerado gerar(Usuario usuario, boolean lembrar) {
        Instant agora = Instant.now();
        Instant expiracao = agora.plus(lembrar ? duracaoLembrar : duracao);
        String token = Jwts.builder()
                .subject(usuario.getEmail())
                .claim("nome", usuario.getNome())
                .claim("perfil", usuario.getPerfil().name())
                .issuedAt(Date.from(agora))
                .expiration(Date.from(expiracao))
                .signWith(key)
                .compact();
        return new TokenGerado(token, expiracao);
    }

    public String extrairEmail(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();
    }

    public record TokenGerado(String token, Instant expiraEm) {}
}

package com.exemplo.academico.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record AlunoDto(Long id,
        @NotBlank @Size(max=120) String nome,
        @NotBlank @Email @Size(max=150) String email,
        @NotBlank @Size(max=30) String numeroMatricula,
        @Past LocalDate dataNascimento,
        @Size(max=30) String telefone) {}

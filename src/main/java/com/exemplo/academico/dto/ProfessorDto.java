package com.exemplo.academico.dto;

import jakarta.validation.constraints.*;

public record ProfessorDto(Long id,
        @NotBlank @Size(max=120) String nome,
        @NotBlank @Email @Size(max=150) String email,
        @Size(max=100) String especialidade) {}

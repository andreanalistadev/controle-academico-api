package com.exemplo.academico.dto;

import jakarta.validation.constraints.*;

public record CursoDto(Long id,
        @NotBlank @Size(max=20) String codigo,
        @NotBlank @Size(max=120) String nome,
        @NotNull @Positive Integer cargaHoraria) {}

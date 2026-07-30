package com.exemplo.academico.dto;

import jakarta.validation.constraints.*;

public record DisciplinaDto(Long id,
        @NotBlank @Size(max=20) String codigo,
        @NotBlank @Size(max=120) String nome,
        @NotNull @Positive Integer cargaHoraria,
        @NotNull @Positive Long cursoId,
        String cursoNome) {}

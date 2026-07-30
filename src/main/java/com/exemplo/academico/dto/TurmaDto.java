package com.exemplo.academico.dto;

import jakarta.validation.constraints.*;

public record TurmaDto(Long id,
        @NotBlank @Size(max=30) String codigo,
        @NotNull @Min(2000) @Max(2100) Integer ano,
        @NotNull @Min(1) @Max(2) Integer semestre,
        @NotNull @Positive Integer vagas,
        @NotNull @Positive Long disciplinaId,
        String disciplinaNome,
        @NotNull @Positive Long professorId,
        String professorNome) {}

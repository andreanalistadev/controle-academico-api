package com.exemplo.academico.dto;

import com.exemplo.academico.entity.StatusMatricula;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record MatriculaDto(Long id,
        @NotNull @Positive Long alunoId,
        String alunoNome,
        @NotNull @Positive Long turmaId,
        String turmaCodigo,
        @PastOrPresent LocalDate dataMatricula,
        StatusMatricula status,
        @DecimalMin("0.0") @DecimalMax("10.0") Double notaFinal) {}

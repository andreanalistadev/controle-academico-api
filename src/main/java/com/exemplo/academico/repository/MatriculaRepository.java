package com.exemplo.academico.repository;
import com.exemplo.academico.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    long countByTurmaIdAndStatus(Long turmaId, com.exemplo.academico.entity.StatusMatricula status);
}

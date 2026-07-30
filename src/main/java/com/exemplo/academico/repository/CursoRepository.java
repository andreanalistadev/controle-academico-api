package com.exemplo.academico.repository;
import com.exemplo.academico.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CursoRepository extends JpaRepository<Curso, Long> {}

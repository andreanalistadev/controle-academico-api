package com.exemplo.academico.repository;
import com.exemplo.academico.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AlunoRepository extends JpaRepository<Aluno, Long> {}

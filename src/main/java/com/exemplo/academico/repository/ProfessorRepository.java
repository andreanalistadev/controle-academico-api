package com.exemplo.academico.repository;
import com.exemplo.academico.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProfessorRepository extends JpaRepository<Professor, Long> {}

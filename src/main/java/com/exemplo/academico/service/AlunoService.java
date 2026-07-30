package com.exemplo.academico.service;

import com.exemplo.academico.dto.AlunoDto;
import com.exemplo.academico.entity.Aluno;
import com.exemplo.academico.exception.ResourceNotFoundException;
import com.exemplo.academico.repository.AlunoRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AlunoService {
    private final AlunoRepository repository;
    public AlunoService(AlunoRepository repository) { this.repository = repository; }
    @Transactional(readOnly=true) public Page<AlunoDto> listar(Pageable p) { return repository.findAll(p).map(this::dto); }
    @Transactional(readOnly=true) public AlunoDto buscar(Long id) { return dto(entidade(id)); }
    @Transactional public AlunoDto criar(AlunoDto d) { return dto(repository.save(preencher(new Aluno(), d))); }
    @Transactional public AlunoDto atualizar(Long id, AlunoDto d) { return dto(repository.save(preencher(entidade(id), d))); }
    @Transactional public void excluir(Long id) { repository.delete(entidade(id)); }
    Aluno entidade(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Aluno", id)); }
    private Aluno preencher(Aluno e, AlunoDto d) { e.setNome(d.nome()); e.setEmail(d.email()); e.setNumeroMatricula(d.numeroMatricula()); e.setDataNascimento(d.dataNascimento()); e.setTelefone(d.telefone()); return e; }
    private AlunoDto dto(Aluno e) { return new AlunoDto(e.getId(),e.getNome(),e.getEmail(),e.getNumeroMatricula(),e.getDataNascimento(),e.getTelefone()); }
}

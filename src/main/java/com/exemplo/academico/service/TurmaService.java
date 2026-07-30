package com.exemplo.academico.service;
import com.exemplo.academico.dto.TurmaDto; import com.exemplo.academico.entity.Turma; import com.exemplo.academico.exception.ResourceNotFoundException; import com.exemplo.academico.repository.TurmaRepository;
import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service public class TurmaService {
    private final TurmaRepository r; private final DisciplinaService disciplinas; private final ProfessorService professores;
    public TurmaService(TurmaRepository r,DisciplinaService d,ProfessorService p){this.r=r;disciplinas=d;professores=p;}
    @Transactional(readOnly=true) public Page<TurmaDto> listar(Pageable p){return r.findAll(p).map(this::dto);}
    @Transactional(readOnly=true) public TurmaDto buscar(Long id){return dto(entidade(id));}
    @Transactional public TurmaDto criar(TurmaDto d){return dto(r.save(fill(new Turma(),d)));}
    @Transactional public TurmaDto atualizar(Long id,TurmaDto d){return dto(r.save(fill(entidade(id),d)));}
    @Transactional public void excluir(Long id){r.delete(entidade(id));}
    Turma entidade(Long id){return r.findById(id).orElseThrow(()->new ResourceNotFoundException("Turma",id));}
    private Turma fill(Turma e,TurmaDto d){e.setCodigo(d.codigo());e.setAno(d.ano());e.setSemestre(d.semestre());e.setVagas(d.vagas());e.setDisciplina(disciplinas.entidade(d.disciplinaId()));e.setProfessor(professores.entidade(d.professorId()));return e;}
    private TurmaDto dto(Turma e){return new TurmaDto(e.getId(),e.getCodigo(),e.getAno(),e.getSemestre(),e.getVagas(),e.getDisciplina().getId(),e.getDisciplina().getNome(),e.getProfessor().getId(),e.getProfessor().getNome());}
}

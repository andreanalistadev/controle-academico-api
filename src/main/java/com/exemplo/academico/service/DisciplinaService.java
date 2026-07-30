package com.exemplo.academico.service;
import com.exemplo.academico.dto.DisciplinaDto; import com.exemplo.academico.entity.Disciplina; import com.exemplo.academico.exception.ResourceNotFoundException; import com.exemplo.academico.repository.DisciplinaRepository;
import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service public class DisciplinaService {
    private final DisciplinaRepository r; private final CursoService cursos;
    public DisciplinaService(DisciplinaRepository r,CursoService cursos){this.r=r;this.cursos=cursos;}
    @Transactional(readOnly=true) public Page<DisciplinaDto> listar(Pageable p){return r.findAll(p).map(this::dto);}
    @Transactional(readOnly=true) public DisciplinaDto buscar(Long id){return dto(entidade(id));}
    @Transactional public DisciplinaDto criar(DisciplinaDto d){return dto(r.save(fill(new Disciplina(),d)));}
    @Transactional public DisciplinaDto atualizar(Long id,DisciplinaDto d){return dto(r.save(fill(entidade(id),d)));}
    @Transactional public void excluir(Long id){r.delete(entidade(id));}
    Disciplina entidade(Long id){return r.findById(id).orElseThrow(()->new ResourceNotFoundException("Disciplina",id));}
    private Disciplina fill(Disciplina e,DisciplinaDto d){e.setCodigo(d.codigo());e.setNome(d.nome());e.setCargaHoraria(d.cargaHoraria());e.setCurso(cursos.entidade(d.cursoId()));return e;}
    private DisciplinaDto dto(Disciplina e){return new DisciplinaDto(e.getId(),e.getCodigo(),e.getNome(),e.getCargaHoraria(),e.getCurso().getId(),e.getCurso().getNome());}
}

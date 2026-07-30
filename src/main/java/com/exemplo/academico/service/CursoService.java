package com.exemplo.academico.service;
import com.exemplo.academico.dto.CursoDto; import com.exemplo.academico.entity.Curso; import com.exemplo.academico.exception.ResourceNotFoundException; import com.exemplo.academico.repository.CursoRepository;
import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service public class CursoService {
    private final CursoRepository r; public CursoService(CursoRepository r){this.r=r;}
    @Transactional(readOnly=true) public Page<CursoDto> listar(Pageable p){return r.findAll(p).map(this::dto);}
    @Transactional(readOnly=true) public CursoDto buscar(Long id){return dto(entidade(id));}
    @Transactional public CursoDto criar(CursoDto d){return dto(r.save(fill(new Curso(),d)));}
    @Transactional public CursoDto atualizar(Long id,CursoDto d){return dto(r.save(fill(entidade(id),d)));}
    @Transactional public void excluir(Long id){r.delete(entidade(id));}
    Curso entidade(Long id){return r.findById(id).orElseThrow(()->new ResourceNotFoundException("Curso",id));}
    private Curso fill(Curso e,CursoDto d){e.setCodigo(d.codigo());e.setNome(d.nome());e.setCargaHoraria(d.cargaHoraria());return e;}
    private CursoDto dto(Curso e){return new CursoDto(e.getId(),e.getCodigo(),e.getNome(),e.getCargaHoraria());}
}

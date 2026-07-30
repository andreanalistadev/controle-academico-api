package com.exemplo.academico.service;
import com.exemplo.academico.dto.ProfessorDto;
import com.exemplo.academico.entity.Professor;
import com.exemplo.academico.exception.ResourceNotFoundException;
import com.exemplo.academico.repository.ProfessorRepository;
import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service public class ProfessorService {
    private final ProfessorRepository r; public ProfessorService(ProfessorRepository r){this.r=r;}
    @Transactional(readOnly=true) public Page<ProfessorDto> listar(Pageable p){return r.findAll(p).map(this::dto);}
    @Transactional(readOnly=true) public ProfessorDto buscar(Long id){return dto(entidade(id));}
    @Transactional public ProfessorDto criar(ProfessorDto d){return dto(r.save(fill(new Professor(),d)));}
    @Transactional public ProfessorDto atualizar(Long id,ProfessorDto d){return dto(r.save(fill(entidade(id),d)));}
    @Transactional public void excluir(Long id){r.delete(entidade(id));}
    Professor entidade(Long id){return r.findById(id).orElseThrow(()->new ResourceNotFoundException("Professor",id));}
    private Professor fill(Professor e,ProfessorDto d){e.setNome(d.nome());e.setEmail(d.email());e.setEspecialidade(d.especialidade());return e;}
    private ProfessorDto dto(Professor e){return new ProfessorDto(e.getId(),e.getNome(),e.getEmail(),e.getEspecialidade());}
}

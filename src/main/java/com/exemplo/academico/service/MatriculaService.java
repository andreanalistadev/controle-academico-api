package com.exemplo.academico.service;
import com.exemplo.academico.dto.MatriculaDto; import com.exemplo.academico.entity.*; import com.exemplo.academico.exception.*; import com.exemplo.academico.repository.MatriculaRepository;
import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.time.LocalDate;
@Service public class MatriculaService {
    private final MatriculaRepository r; private final AlunoService alunos; private final TurmaService turmas;
    public MatriculaService(MatriculaRepository r,AlunoService a,TurmaService t){this.r=r;alunos=a;turmas=t;}
    @Transactional(readOnly=true) public Page<MatriculaDto> listar(Pageable p){return r.findAll(p).map(this::dto);}
    @Transactional(readOnly=true) public MatriculaDto buscar(Long id){return dto(entidade(id));}
    @Transactional public MatriculaDto criar(MatriculaDto d){
        Turma turma=turmas.entidade(d.turmaId());
        if(r.countByTurmaIdAndStatus(turma.getId(),StatusMatricula.ATIVA)>=turma.getVagas()) throw new BusinessException("Não há vagas disponíveis nesta turma");
        return dto(r.save(fill(new Matricula(),d)));
    }
    @Transactional public MatriculaDto atualizar(Long id,MatriculaDto d){return dto(r.save(fill(entidade(id),d)));}
    @Transactional public void excluir(Long id){r.delete(entidade(id));}
    private Matricula entidade(Long id){return r.findById(id).orElseThrow(()->new ResourceNotFoundException("Matrícula",id));}
    private Matricula fill(Matricula e,MatriculaDto d){e.setAluno(alunos.entidade(d.alunoId()));e.setTurma(turmas.entidade(d.turmaId()));e.setDataMatricula(d.dataMatricula()==null?LocalDate.now():d.dataMatricula());e.setStatus(d.status()==null?StatusMatricula.ATIVA:d.status());e.setNotaFinal(d.notaFinal());return e;}
    private MatriculaDto dto(Matricula e){return new MatriculaDto(e.getId(),e.getAluno().getId(),e.getAluno().getNome(),e.getTurma().getId(),e.getTurma().getCodigo(),e.getDataMatricula(),e.getStatus(),e.getNotaFinal());}
}

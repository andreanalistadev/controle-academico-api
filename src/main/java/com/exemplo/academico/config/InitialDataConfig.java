package com.exemplo.academico.config;
import com.exemplo.academico.entity.*; import com.exemplo.academico.repository.*; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.*; import org.springframework.security.crypto.password.PasswordEncoder; import java.time.LocalDate;
@Configuration public class InitialDataConfig {
 @Bean CommandLineRunner initialData(AlunoRepository ar,ProfessorRepository pr,CursoRepository cr,DisciplinaRepository dr,TurmaRepository tr,MatriculaRepository mr,UsuarioRepository ur,PasswordEncoder encoder){
  return args->{
   if(ur.count()==0){Usuario u=new Usuario();u.setNome("Admin Sistema");u.setEmail("admin@academia.com");u.setSenha(encoder.encode("Admin@123"));u.setPerfil(PerfilUsuario.ADMIN);u.setAtivo(true);ur.save(u);}
   if(cr.count()>0)return;
   Curso c=new Curso();c.setCodigo("ADS");c.setNome("Análise e Desenvolvimento de Sistemas");c.setCargaHoraria(2000);cr.save(c);
   Professor p=new Professor();p.setNome("Ana Souza");p.setEmail("ana.souza@academico.local");p.setEspecialidade("Engenharia de Software");pr.save(p);
   Aluno a=new Aluno();a.setNome("João Silva");a.setEmail("joao.silva@academico.local");a.setNumeroMatricula("20260001");a.setDataNascimento(LocalDate.of(2002,5,10));ar.save(a);
   Disciplina d=new Disciplina();d.setCodigo("POO01");d.setNome("Programação Orientada a Objetos");d.setCargaHoraria(80);d.setCurso(c);dr.save(d);
   Turma t=new Turma();t.setCodigo("POO01-2026-1");t.setAno(2026);t.setSemestre(1);t.setVagas(40);t.setDisciplina(d);t.setProfessor(p);tr.save(t);
   Matricula m=new Matricula();m.setAluno(a);m.setTurma(t);m.setDataMatricula(LocalDate.now());m.setStatus(StatusMatricula.ATIVA);mr.save(m);
  };
 }
}

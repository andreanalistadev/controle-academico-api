package com.exemplo.academico.controller;
import com.exemplo.academico.dto.AlunoDto; import com.exemplo.academico.service.AlunoService; import jakarta.validation.Valid; import org.springframework.data.domain.*; import org.springframework.data.web.PageableDefault; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/alunos") public class AlunoController {
 private final AlunoService s; public AlunoController(AlunoService s){this.s=s;}
 @GetMapping public Page<AlunoDto> listar(@PageableDefault(size=20,sort="nome") Pageable p){return s.listar(p);}
 @GetMapping("/{id}") public AlunoDto buscar(@PathVariable Long id){return s.buscar(id);}
 @PostMapping public ResponseEntity<AlunoDto> criar(@Valid @RequestBody AlunoDto d){return ResponseEntity.status(HttpStatus.CREATED).body(s.criar(d));}
 @PutMapping("/{id}") public AlunoDto atualizar(@PathVariable Long id,@Valid @RequestBody AlunoDto d){return s.atualizar(id,d);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){s.excluir(id);}
}

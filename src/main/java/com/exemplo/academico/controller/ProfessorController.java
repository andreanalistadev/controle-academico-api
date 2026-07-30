package com.exemplo.academico.controller;
import com.exemplo.academico.dto.ProfessorDto; import com.exemplo.academico.service.ProfessorService; import jakarta.validation.Valid; import org.springframework.data.domain.*; import org.springframework.data.web.PageableDefault; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/professores") public class ProfessorController {
 private final ProfessorService s; public ProfessorController(ProfessorService s){this.s=s;}
 @GetMapping public Page<ProfessorDto> listar(@PageableDefault(size=20,sort="nome") Pageable p){return s.listar(p);}
 @GetMapping("/{id}") public ProfessorDto buscar(@PathVariable Long id){return s.buscar(id);}
 @PostMapping public ResponseEntity<ProfessorDto> criar(@Valid @RequestBody ProfessorDto d){return ResponseEntity.status(HttpStatus.CREATED).body(s.criar(d));}
 @PutMapping("/{id}") public ProfessorDto atualizar(@PathVariable Long id,@Valid @RequestBody ProfessorDto d){return s.atualizar(id,d);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){s.excluir(id);}
}

package com.exemplo.academico.controller;
import com.exemplo.academico.dto.DisciplinaDto; import com.exemplo.academico.service.DisciplinaService; import jakarta.validation.Valid; import org.springframework.data.domain.*; import org.springframework.data.web.PageableDefault; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/disciplinas") public class DisciplinaController {
 private final DisciplinaService s; public DisciplinaController(DisciplinaService s){this.s=s;}
 @GetMapping public Page<DisciplinaDto> listar(@PageableDefault(size=20,sort="nome") Pageable p){return s.listar(p);}
 @GetMapping("/{id}") public DisciplinaDto buscar(@PathVariable Long id){return s.buscar(id);}
 @PostMapping public ResponseEntity<DisciplinaDto> criar(@Valid @RequestBody DisciplinaDto d){return ResponseEntity.status(HttpStatus.CREATED).body(s.criar(d));}
 @PutMapping("/{id}") public DisciplinaDto atualizar(@PathVariable Long id,@Valid @RequestBody DisciplinaDto d){return s.atualizar(id,d);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){s.excluir(id);}
}

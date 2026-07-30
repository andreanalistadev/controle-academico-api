package com.exemplo.academico.controller;
import com.exemplo.academico.dto.CursoDto; import com.exemplo.academico.service.CursoService; import jakarta.validation.Valid; import org.springframework.data.domain.*; import org.springframework.data.web.PageableDefault; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/cursos") public class CursoController {
 private final CursoService s; public CursoController(CursoService s){this.s=s;}
 @GetMapping public Page<CursoDto> listar(@PageableDefault(size=20,sort="nome") Pageable p){return s.listar(p);}
 @GetMapping("/{id}") public CursoDto buscar(@PathVariable Long id){return s.buscar(id);}
 @PostMapping public ResponseEntity<CursoDto> criar(@Valid @RequestBody CursoDto d){return ResponseEntity.status(HttpStatus.CREATED).body(s.criar(d));}
 @PutMapping("/{id}") public CursoDto atualizar(@PathVariable Long id,@Valid @RequestBody CursoDto d){return s.atualizar(id,d);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){s.excluir(id);}
}

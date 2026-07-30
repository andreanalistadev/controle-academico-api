package com.exemplo.academico.controller;
import com.exemplo.academico.dto.MatriculaDto; import com.exemplo.academico.service.MatriculaService; import jakarta.validation.Valid; import org.springframework.data.domain.*; import org.springframework.data.web.PageableDefault; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/matriculas") public class MatriculaController {
 private final MatriculaService s; public MatriculaController(MatriculaService s){this.s=s;}
 @GetMapping public Page<MatriculaDto> listar(@PageableDefault(size=20,sort="dataMatricula") Pageable p){return s.listar(p);}
 @GetMapping("/{id}") public MatriculaDto buscar(@PathVariable Long id){return s.buscar(id);}
 @PostMapping public ResponseEntity<MatriculaDto> criar(@Valid @RequestBody MatriculaDto d){return ResponseEntity.status(HttpStatus.CREATED).body(s.criar(d));}
 @PutMapping("/{id}") public MatriculaDto atualizar(@PathVariable Long id,@Valid @RequestBody MatriculaDto d){return s.atualizar(id,d);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){s.excluir(id);}
}

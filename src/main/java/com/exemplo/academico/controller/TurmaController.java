package com.exemplo.academico.controller;
import com.exemplo.academico.dto.TurmaDto; import com.exemplo.academico.service.TurmaService; import jakarta.validation.Valid; import org.springframework.data.domain.*; import org.springframework.data.web.PageableDefault; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/turmas") public class TurmaController {
 private final TurmaService s; public TurmaController(TurmaService s){this.s=s;}
 @GetMapping public Page<TurmaDto> listar(@PageableDefault(size=20,sort="codigo") Pageable p){return s.listar(p);}
 @GetMapping("/{id}") public TurmaDto buscar(@PathVariable Long id){return s.buscar(id);}
 @PostMapping public ResponseEntity<TurmaDto> criar(@Valid @RequestBody TurmaDto d){return ResponseEntity.status(HttpStatus.CREATED).body(s.criar(d));}
 @PutMapping("/{id}") public TurmaDto atualizar(@PathVariable Long id,@Valid @RequestBody TurmaDto d){return s.atualizar(id,d);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){s.excluir(id);}
}

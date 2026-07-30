package com.exemplo.academico.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cursos", uniqueConstraints = @UniqueConstraint(name = "uk_curso_codigo", columnNames = "codigo"))
public class Curso {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 20) private String codigo;
    @Column(nullable = false, length = 120) private String nome;
    @Column(nullable = false) private Integer cargaHoraria;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Integer getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(Integer cargaHoraria) { this.cargaHoraria = cargaHoraria; }
}

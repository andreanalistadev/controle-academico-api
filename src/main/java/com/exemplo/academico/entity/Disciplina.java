package com.exemplo.academico.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "disciplinas", uniqueConstraints = @UniqueConstraint(name = "uk_disciplina_codigo", columnNames = "codigo"))
public class Disciplina {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 20) private String codigo;
    @Column(nullable = false, length = 120) private String nome;
    @Column(nullable = false) private Integer cargaHoraria;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "curso_id", nullable = false, foreignKey = @ForeignKey(name = "fk_disciplina_curso"))
    private Curso curso;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Integer getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(Integer cargaHoraria) { this.cargaHoraria = cargaHoraria; }
    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }
}

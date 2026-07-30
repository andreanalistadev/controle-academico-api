package com.exemplo.academico.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "professores", uniqueConstraints = @UniqueConstraint(name = "uk_professor_email", columnNames = "email"))
public class Professor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 120) private String nome;
    @Column(nullable = false, length = 150) private String email;
    @Column(length = 100) private String especialidade;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
}

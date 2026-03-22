package com.learn.teste.Usuario.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "Usuario")
public class UsuarioModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "COD_USUARIO")
    private Long id;

    @Column(name = "NOME_USUARIO")
    private String nome;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public UsuarioModel() {}

    public UsuarioModel(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }
}

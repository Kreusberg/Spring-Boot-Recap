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

    @Column(name = "COD_USUARIO_PRINCIPAL")
    private Long idUsuarioPrincipal;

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

    public Long getIdUsuarioPrincipal() {
        return idUsuarioPrincipal;
    }

    public void setIdUsuarioPrincipal(Long idUsuarioPrincipal) {
        this.idUsuarioPrincipal = idUsuarioPrincipal;
    }

    public UsuarioModel() {}

    public UsuarioModel(Long idUsuarioPrincipal, String nome, Long id) {
        this.idUsuarioPrincipal = idUsuarioPrincipal;
        this.nome = nome;
        this.id = id;
    }
}

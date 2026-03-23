package com.learn.teste.Usuario.Repository;

import com.learn.teste.Usuario.Model.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long> {

    List<UsuarioModel> findByidUsuarioPrincipal(Long id);

}

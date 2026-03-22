package com.learn.teste.Usuario.Service;

import com.learn.teste.Usuario.Model.UsuarioModel;
import com.learn.teste.Usuario.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<UsuarioModel> obterUsuarios() {
        return usuarioRepository.findAll();
    }

    public Optional<UsuarioModel> obterUsuarioPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    public UsuarioModel adicionarUsuario(UsuarioModel usuario) {
        return usuarioRepository.save(usuario);
    }

    public UsuarioModel atualizarUsuario(Long id, UsuarioModel usuarioDetalhes) throws Exception {
        UsuarioModel usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new Exception("Usuário não encontrado com o ID " + id));

        usuario.setNome(usuarioDetalhes.getNome());

        return usuarioRepository.save(usuario);
    }

    public void deletarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }


}

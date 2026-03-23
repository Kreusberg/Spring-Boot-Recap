package com.learn.teste.Usuario.Service;

import com.learn.teste.Usuario.Model.UsuarioModel;
import com.learn.teste.Usuario.Repository.UsuarioRepository;
import org.aspectj.apache.bcel.classfile.Module;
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

    public UsuarioModel definirUsuarioPrincipal(Long id, Long idUsuarioPrincipal) throws Exception {

        UsuarioModel usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new Exception("Não foi possível localizar o usuário de id " + id));

        boolean usuarioPrincipalExiste = usuarioRepository.existsById(idUsuarioPrincipal);

        if (!usuarioPrincipalExiste) {
            throw new Exception("Não foi posível encontrar o usuário principal de id " + idUsuarioPrincipal);
        }

        if (id.equals(idUsuarioPrincipal)) {
            throw new Exception("O usuário e usuário principal não podem ser iguais");
        }

        usuario.setIdUsuarioPrincipal(idUsuarioPrincipal);

        return usuarioRepository.save(usuario);

    }

    public List<UsuarioModel> ObterUsuariosPorUsuarioPrincipal(Long id) {

        return usuarioRepository.findByidUsuarioPrincipal(id);

    }
}






















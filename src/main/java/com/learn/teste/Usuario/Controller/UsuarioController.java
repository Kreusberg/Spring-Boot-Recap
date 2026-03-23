package com.learn.teste.Usuario.Controller;

import com.learn.teste.Usuario.Model.UsuarioModel;
import com.learn.teste.Usuario.Service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("usuarios")
    public List<UsuarioModel> obterUsuarios() {
        return usuarioService.obterUsuarios();
    }

    @GetMapping("usuarios/{id}")
    public ResponseEntity<UsuarioModel> obterUsuarioPorId(@PathVariable Long id) {
        UsuarioModel usuario = usuarioService.obterUsuarioPorId(id)
                .orElseThrow();

        return ResponseEntity.ok(usuario);
    }

    @PostMapping("/usuarios")
    public UsuarioModel adicionarUsuario(@RequestBody UsuarioModel usuario) {
        return usuarioService.adicionarUsuario(usuario);
    }

    @PutMapping("usuarios/{id}")
    public ResponseEntity<UsuarioModel> atualizarUsuario(@PathVariable Long id, @RequestBody UsuarioModel usuarioDetalhes) throws Exception {
        UsuarioModel usuario = usuarioService.atualizarUsuario(id, usuarioDetalhes);

        return ResponseEntity.ok(usuario);
    }

    @DeleteMapping("usuarios/{id}")
    public ResponseEntity<UsuarioModel> deletarUsuario(@PathVariable Long id) {
        usuarioService.deletarUsuario(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("usuarios/{id}/{idClientePrincipal}")
    public ResponseEntity<UsuarioModel> definirUsuarioPrincipal(@PathVariable Long id, @PathVariable Long idClientePrincipal) throws Exception {

        UsuarioModel usuario = usuarioService.definirUsuarioPrincipal(id, idClientePrincipal);

        return ResponseEntity.ok(usuario);
    }

    @GetMapping("teste/{id}")
    public List<UsuarioModel> obterUsuariosPorClientePrincipal(@PathVariable Long id) {
        return usuarioService.ObterUsuariosPorUsuarioPrincipal(id);
    }
}






































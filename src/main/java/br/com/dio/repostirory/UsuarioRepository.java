package br.com.dio.repostirory;

import br.com.dio.domain.Usuario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UsuarioRepository {
    private List<Usuario> usuarios = new ArrayList<>();


    public void adicionar(Usuario usuario) {
        if (usuario == null) {
            System.out.println("Erro ao cadastrar usuario");
            return;
        }
        usuarios.add(usuario);
    }
    public List<Usuario> getUsuarios() {
        return Collections.unmodifiableList(usuarios);
    }

}

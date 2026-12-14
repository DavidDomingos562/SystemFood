package br.com.dio.services;

import br.com.dio.domain.Usuario;
import br.com.dio.repostirory.UsuarioRepository;

public class UserServices {

    private UsuarioRepository usuarioRepository;

    public UserServices(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario cadastrarUsuario(String nome, String email) {
        Usuario usuario = Usuario.UsuarioBuilder.anUsuario()
                .nome(nome)
                .email(email)
                .build();
        usuarioRepository.adicionar(usuario);
        return usuario;

    }
    public void listarUsuarios() {
        usuarioRepository.getUsuarios().forEach(System.out::println);
    }


}

package br.com.dio.services;

import br.com.dio.domain.Usuario;

public class UserServices {

    public void cadastrarUsuario(String nome, String email) {
        Usuario usuario = Usuario.UsuarioBuilder.anUsuario()
                .nome(nome)
                .email(email)
                .build();

    }
}

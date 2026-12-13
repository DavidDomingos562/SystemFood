package br.com.dio.domain;

import lombok.Getter;

import java.util.concurrent.atomic.AtomicInteger;

@Getter
public class Usuario {
    private static AtomicInteger GERADOR_ID = new AtomicInteger(1);

    private final int id;
    private String nome;
    private String email;

    public Usuario(String nome, String email) {
        this.id = GERADOR_ID.getAndIncrement();
        this.nome = nome;
        this.email = email;
    }


    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public static final class UsuarioBuilder {
        private String nome;
        private String email;

        private UsuarioBuilder() {
        }

        public static UsuarioBuilder anUsuario() {
            return new UsuarioBuilder();
        }

        public UsuarioBuilder nome(String nome) {
            this.nome = nome;
            return this;
        }

        public UsuarioBuilder email(String email) {
            this.email = email;
            return this;
        }

        public Usuario build() {
            return new Usuario(nome, email);
        }
    }
}

package br.com.dio.domain;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.util.concurrent.atomic.AtomicInteger;

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
public class Usuario {
    private static AtomicInteger GERADOR_ID = new AtomicInteger(1);

    @EqualsAndHashCode.Include
    private final int id;

    private String nome;
    private String email;

    @Builder
    public Usuario(String nome, String email) {
        this.id = GERADOR_ID.getAndIncrement();
        this.nome = nome;
        this.email = email;
    }


    @Override
    public String toString() {
        return "Usuario{" +
                "nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                '}';
    }



}

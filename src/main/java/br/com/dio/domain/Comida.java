package br.com.dio.domain;

import lombok.Getter;

@Getter
public class Comida {
    private String nome;
    private String descricao;
    private double preco;

    public Comida(String nome, String descricao, double preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Comida{" +
                "nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", preco=" + preco +
                '}';
    }
}

package br.com.dio.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Comida {
    private Restaurante restaurante;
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
                "restaurante=" + restaurante.getNome() +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", preco=" + preco +
                '}';
    }
}

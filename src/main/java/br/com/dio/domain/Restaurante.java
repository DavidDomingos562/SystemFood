package br.com.dio.domain;

import br.com.dio.domain.enums.Categoria;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Getter
public class Restaurante {
    private static AtomicInteger GERADOR_ID = new AtomicInteger(1);

    private int id;
    private String nome;
    private String descricao;
    private Categoria categoria;
    private List<Comidas> comidas = new ArrayList<>();

    public Restaurante(String nome, String descricao, Categoria categoria) {
        this.id = GERADOR_ID.getAndIncrement();
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Restaurante{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", categoria=" + categoria +
                '}';
    }

    public static final class RestauranteBuilder {
        private String nome;
        private String descricao;
        private Categoria categoria;

        private RestauranteBuilder() {
        }

        public static RestauranteBuilder aRestaurante() {
            return new RestauranteBuilder();
        }

        public RestauranteBuilder nome(String nome) {
            this.nome = nome;
            return this;
        }

        public RestauranteBuilder descricao(String descricao) {
            this.descricao = descricao;
            return this;
        }

        public RestauranteBuilder categoria(Categoria categoria) {
            this.categoria = categoria;
            return this;
        }

        public Restaurante build() {
            if(nome == null || nome.isBlank()){
                throw new IllegalArgumentException("Nome nulo ou vazio");
            }else if(categoria == null){
                throw new IllegalArgumentException("Categoria invalida ou nula");
            }
            return new Restaurante(nome, descricao, categoria);
        }
    }
}

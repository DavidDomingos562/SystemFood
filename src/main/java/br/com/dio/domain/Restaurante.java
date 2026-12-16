package br.com.dio.domain;

import br.com.dio.domain.enums.Categoria;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;


@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
public class Restaurante {
    private static final AtomicInteger GERADOR_ID = new AtomicInteger(1);

    @EqualsAndHashCode.Include
    private int id;

    private String nome;
    private String descricao;
    private Categoria categoria;
    private List<Comida> comidas = new ArrayList<>();
    private List<Pedido> pedidosRecebidos = new ArrayList<>();

    @Builder
    public Restaurante(String nome, String descricao, Categoria categoria) {
        this.id = GERADOR_ID.getAndIncrement();
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
    }

    public void verPedidosRecebidos() {
        for (Pedido pedido : pedidosRecebidos) {
            System.out.println(pedido);
        }
    }

    public void receberPedido(Pedido pedido) {
        pedidosRecebidos.add(pedido);
    }

    public Comida adicionarComida(Comida comida) {

        if (comida == null) {
            System.out.println("Algo deu Errado");
            return null;
        }
        comida.setRestaurante(this);
        this.comidas.add(comida);
        System.out.println("Comida adicionada!");
        return comida;
    }

    public void removerComida(Comida comida) {
        if (comida == null || !comidas.remove(comida)) {
            System.out.println("Comida não encontrada!");
            return;
        }
        System.out.println("Comida removida comida!");
    }

    public void listarComidas() {
        if (this.comidas.isEmpty()) {
            System.out.println("Não tem comidas!");
            return;
        }
        comidas.forEach(System.out::println);
    }

    public void aceitar(Pedido pedido) {
        verificarPedido(pedido);
        pedido.aceita();
    }

    public void cancelar(Pedido pedido) {
        verificarPedido(pedido);
        pedido.cancelar();
    }

    public void verificarPedido(Pedido pedido) {
        if (!pedidosRecebidos.contains(pedido)) {
            throw new IllegalArgumentException("Pedido não encontrado!");
        }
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



}

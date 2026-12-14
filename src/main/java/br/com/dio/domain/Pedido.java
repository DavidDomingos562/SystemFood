package br.com.dio.domain;

import br.com.dio.domain.enums.StatusPedido;
import lombok.Getter;

import java.util.List;

@Getter
public class Pedido {
    private final Usuario usuario;
    private final Restaurante restaurante;
    private final List<ItemCarrinho> itens;
    private final double preco;
    private StatusPedido status =  StatusPedido.PENDENTE;

    public Pedido(Usuario usuario, Restaurante restaurante, List<ItemCarrinho> itens, double preco) {
        this.usuario = usuario;
        this.restaurante = restaurante;
        this.itens = itens;
        this.preco = preco;
    }
    public void aceita() {
        responder(StatusPedido.ACEITO);
    }

    public void cancelar() {
        responder(StatusPedido.CANCELADO);
    }

    public void responder(StatusPedido novoStatus) {
        if (status != StatusPedido.PENDENTE) {
            throw new IllegalArgumentException("Esse pedido ja foi respondido");
        }
        status = novoStatus;

    }
    @Override
    public String toString() {
        return "Pedido{" +
                usuario +
                ", restaurante=" + restaurante.getNome() +
                ", itens=" + itens.getFirst().getComida().getNome() +
                ", preco=" + preco +
                ", status=" + status +
                '}';
    }
}

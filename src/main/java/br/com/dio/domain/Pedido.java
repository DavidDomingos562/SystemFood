package br.com.dio.domain;

import br.com.dio.domain.enums.StatusPedido;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
@Getter
public class Pedido {
    private final Usuario usuario;
    private final Restaurante restaurante;
    private final List<ItemCarrinho> itens;
    private final double preco;
    private StatusPedido status =  StatusPedido.PENDENTE;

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
    public String todosPedidos(){
        StringBuilder sb = new StringBuilder();
        for (ItemCarrinho item : itens) {
            sb.append(item.getComida().getNome()).append(", ");
        }
        return sb.toString();

    }
    @Override
    public String toString() {
        return "Pedido{" +
                usuario +
                ", restaurante=" + restaurante.getNome() +
                ", itens=" + todosPedidos() +
                ", preco=" + preco +
                ", status=" + status +
                '}';
    }
}

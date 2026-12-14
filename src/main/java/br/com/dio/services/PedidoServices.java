package br.com.dio.services;

import br.com.dio.domain.*;
import br.com.dio.domain.interfaces.Notificar;

import java.util.List;

public class PedidoServices {
    private final Notificar notificar;

    public PedidoServices(Notificar notificar) {
        this.notificar = notificar;
    }

    public Pedido finalizarPedido(Usuario usuario, Carrinho carrinho) {
        List<ItemCarrinho> itens = carrinho.getComidas();
        if (itens.isEmpty()) {
            throw new IllegalArgumentException("Nenhum Item carrinho encontrado");
        }
        Restaurante restaurante = itens.getFirst().getComida().getRestaurante();
        double total = carrinho.calcularTotal();

        Pedido pedido = new Pedido(usuario, restaurante, itens, total);
        restaurante.receberPedido(pedido);
        notificar.notificarPedido(pedido);
        carrinho.limparCarrinho();

        return pedido;

    }
}

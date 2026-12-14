package br.com.dio.domain;

import br.com.dio.domain.interfaces.Notificar;

public class NotificadorConsole implements Notificar {


    @Override
    public void notificarPedido(Pedido pedido) {
        System.out.println("Novo pedido para " + pedido.getRestaurante().getNome());
        System.out.println("Cliente: " + pedido.getUsuario().getNome());
        pedido.getItens().forEach(item -> System.out.println(
                "- " + item.getQuantidade() + "x " + item.getComida().getNome()));
        System.out.printf("Total: R$ %.2f%n", pedido.getPreco());
    }
}

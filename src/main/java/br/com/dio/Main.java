package br.com.dio;

import br.com.dio.domain.*;
import br.com.dio.domain.enums.Categoria;
import br.com.dio.domain.interfaces.Notificar;
import br.com.dio.repostirory.RestauranteRepository;
import br.com.dio.repostirory.UsuarioRepository;
import br.com.dio.services.PedidoServices;
import br.com.dio.services.RestauranteServices;
import br.com.dio.services.UserServices;


public class Main {
    public static void main(String[] args) {
        Carrinho carrinho = new Carrinho();
        Notificar notificar = new NotificadorConsole();
        PedidoServices pedidoServices = new PedidoServices(notificar);

        RestauranteRepository restauranteRepository = new RestauranteRepository();
        RestauranteServices restauranteServices = new RestauranteServices(restauranteRepository);

        UsuarioRepository usuarioRepository = new UsuarioRepository();
        UserServices usuarioServices = new UserServices(usuarioRepository);

        Usuario david = usuarioServices.cadastrarUsuario(
                "David",
                "david123@gmail.com"
        );
        Usuario marissol = usuarioServices.cadastrarUsuario(
                "Marissol",
                "marissol12@gmail.com"
        );
        Restaurante valPizzaria = restauranteServices.cadastrarRestaurante(
                "Pizzaria do Val",
                "A melhor pizzaria do cariri",
                Categoria.PIZZARIA);
        Restaurante nanda = restauranteServices.cadastrarRestaurante(
                "Nanda Burgers",
                "Hamburguers gurmer",
                Categoria.HAMBUERGUERIA);
        Restaurante matutus = restauranteServices.cadastrarRestaurante(
                "Matutus Pizzaria",
                "Pizzaria de matutu",
                Categoria.PIZZARIA
        );
        Restaurante mariaPitanga = restauranteServices.cadastrarRestaurante(
                "Maria Pitanga",
                "A melhor açaiteria que você vai encontrar",
                Categoria.SORVETERIA
        );
        Comida pizzaCalabresaVal = restauranteServices.adicionarComida(1, new Comida(
                "Pizza de Calabresa", "Massa Artesanal com cheddar", 59.99
        ));
        Comida pizzaCarneDeSolVal = restauranteServices.adicionarComida(1, new Comida(
           "Pizza de Carne de Sol", "Massa Artesanal com catupiry", 49.99
        ));
        Comida refriCocaVal = restauranteServices.adicionarComida(1, new Comida(
                "Coca Cola", "", 12
        ));


        carrinho.adicionarComida(pizzaCalabresaVal, 2);
        carrinho.adicionarComida(pizzaCarneDeSolVal, 1);


        System.out.println("-=-=-=-=-==--=-=-=-=-=-=-=-=");
        Pedido pedido = pedidoServices.finalizarPedido(marissol, carrinho);
        System.out.println("-=--=-==--=-=-==--=-=");
        valPizzaria.aceitar(pedido);
        valPizzaria.verPedidosRecebidos();

    }



}
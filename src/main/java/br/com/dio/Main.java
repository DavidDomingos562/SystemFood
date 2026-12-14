package br.com.dio;

import br.com.dio.domain.Carrinho;
import br.com.dio.domain.Comida;
import br.com.dio.domain.Restaurante;
import br.com.dio.domain.enums.Categoria;
import br.com.dio.repostirory.RestauranteRepository;
import br.com.dio.repostirory.UsuarioRepository;
import br.com.dio.services.RestauranteServices;
import br.com.dio.services.UserServices;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Carrinho carrinho = new Carrinho();
        RestauranteRepository restauranteRepository = new RestauranteRepository();
        RestauranteServices restauranteServices = new RestauranteServices(restauranteRepository);
        UsuarioRepository usuarioRepository = new UsuarioRepository();
        UserServices usuarioServices = new UserServices(usuarioRepository);
        usuarioServices.cadastrarUsuario(
                "David",
                "david123@gmail.com"
        );
        usuarioServices.cadastrarUsuario(
                "Marissol",
                "marissol12@gmail.com"
        );
        restauranteServices.cadastrarRestaurante(
                "Pizzaria do Val",
                "A melhor pizzaria do cariri",
                Categoria.PIZZARIA);
        Restaurante nanda = restauranteServices.cadastrarRestaurante(
                "Nanda Burgers",
                "Hamburguers gurmer",
                Categoria.HAMBUERGUERIA);
        restauranteServices.cadastrarRestaurante(
                "Matutus Pizzaria",
                "Pizzaria de matutu",
                Categoria.PIZZARIA
        );
        restauranteServices.cadastrarRestaurante(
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


        System.out.println("=--==--==--=-=-=--=");
        restauranteServices.listarComidas(1);

        System.out.println("=--=-=-=-=-=-=-==--==--=--==-");
        carrinho.adicionarComida(pizzaCalabresaVal, 2);
        carrinho.adicionarComida(pizzaCarneDeSolVal, 1);
        System.out.println("=--=-=--=-=-==--=-=-=--=-=-=-=");
        carrinho.mostrarCarrinho();
        System.out.println("--=-=-=-=-=-=-=-==--=-==-");
        carrinho.calcularTotal();
        System.out.println("=-=-=-=-=-=-=-=-=-");
        carrinho.removerUmaUnidade(pizzaCalabresaVal);
        System.out.println("-=-==--=-=--=-");
        carrinho.mostrarCarrinho();


    }



}
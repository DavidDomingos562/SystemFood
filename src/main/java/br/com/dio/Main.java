package br.com.dio;

import br.com.dio.domain.Restaurante;
import br.com.dio.domain.enums.Categoria;
import br.com.dio.repostirory.RestauranteRepository;
import br.com.dio.repostirory.UsuarioRepository;
import br.com.dio.services.RestauranteServices;
import br.com.dio.services.UserServices;

public class Main {
    public static void main(String[] args) {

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
        restauranteServices.cadastrarRestaurante(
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
        restauranteServices.listarRestaurantes();
        usuarioServices.listarUsuarios();

    }
}
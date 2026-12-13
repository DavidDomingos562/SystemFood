package br.com.dio.services;

import br.com.dio.domain.Restaurante;
import br.com.dio.domain.enums.Categoria;
import br.com.dio.repostirory.RestauranteRepository;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class RestauranteServices {
    private RestauranteRepository restauranteRepository;

    public RestauranteServices(RestauranteRepository restauranteRepository) {
        this.restauranteRepository = restauranteRepository;
    }

    public void cadastrarRestaurante(String nome, String descricao, Categoria categoria) {
        Restaurante restaurante = Restaurante.RestauranteBuilder.aRestaurante()
                .nome(nome)
                .descricao(descricao)
                .categoria(categoria)
                .build();
        restauranteRepository.adicionar(restaurante);
    }

    public void listarRestaurantes() {
        Map<Categoria, List<Restaurante>> collect = restauranteRepository.getRestaurantes().stream()
                .collect(Collectors.groupingBy(Restaurante::getCategoria));
        System.out.println(collect);
    }
}

package br.com.dio.services;

import br.com.dio.domain.Comida;
import br.com.dio.domain.Restaurante;
import br.com.dio.domain.enums.Categoria;
import br.com.dio.repostirory.RestauranteRepository;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class RestauranteServices {
    private RestauranteRepository restauranteRepository;

    public RestauranteServices(RestauranteRepository restauranteRepository) {
        this.restauranteRepository = restauranteRepository;
    }

    public Restaurante cadastrarRestaurante(String nome, String descricao, Categoria categoria) {
        Restaurante restaurante = Restaurante.builder()
                .nome(nome)
                .descricao(descricao)
                .categoria(categoria)
                .build();
        restauranteRepository.adicionar(restaurante);
        return restaurante;
    }

    public Comida adicionarComida(int idRestaurante, String nome,String descricao, double valor) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Comida invalida");
        }else if (valor <= 0) {
            throw new IllegalArgumentException("Valor invalida");
        }
        Comida comida = Comida.builder().nome(nome).descricao(descricao).preco(valor).build();
        return buscarRestaurante(idRestaurante).adicionarComida(comida);

    }
    public void listarComidas(int idRestaurante){
        buscarRestaurante(idRestaurante).listarComidas();
    }

    public void listarRestaurantes() {
        Map<Categoria, List<Restaurante>> collect = restauranteRepository.getRestaurantes().stream()
                .collect(Collectors.groupingBy(Restaurante::getCategoria));
        System.out.println(collect);
    }

    public Restaurante buscarRestaurante(int idRestaurante){
        return restauranteRepository.buscarPorId(idRestaurante)
                .orElseThrow(() -> new IllegalArgumentException("Restaurante inexistente"));
    }

}

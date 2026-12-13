package br.com.dio.repostirory;

import br.com.dio.domain.Restaurante;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Getter
public class RestauranteRepository {
    private List<Restaurante> restaurantes = new ArrayList<>();



    public void adicionar(Restaurante restaurante){
        if(this.restaurantes == null){
            System.out.println("Erro ao cadastrar restaurante");
            return;
        }
        this.restaurantes.add(restaurante);
        System.out.println("Restaurante adicionado com sucesso");
    }

    public List<Restaurante> getRestaurantes() {
        return Collections.unmodifiableList(restaurantes);
    }
    public Optional<Restaurante> buscarPorId(int idRestaurante){
        return restaurantes.stream()
                .filter(r -> r.getId() == idRestaurante)
                .findFirst();
    }
}

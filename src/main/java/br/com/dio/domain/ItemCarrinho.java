package br.com.dio.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ItemCarrinho {
    private Comida comida;
    private int quantidade;

    public double calcularCarrinho() {
        return comida.getPreco() * quantidade;
    }

    //Metodo Criado Para Remover Somente uma unidade
    public void diminuirUmaUnidade(){
        if(quantidade > 0){
            quantidade--;
        }
    }
}

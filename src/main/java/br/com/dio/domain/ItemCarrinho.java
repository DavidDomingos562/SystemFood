package br.com.dio.domain;

import lombok.Getter;

@Getter
public class ItemCarrinho {
    private Comida comida;
    private int quantidade;

    public ItemCarrinho(Comida comida, int quantidade) {
        this.comida = comida;
        this.quantidade = quantidade;
    }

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

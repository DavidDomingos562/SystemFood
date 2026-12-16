package br.com.dio.domain;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Carrinho {
    private List<ItemCarrinho> comidas = new ArrayList<>();

    public void adicionarComida(Comida comida, int quantidade) {
        if (comida == null || quantidade <= 0) {
            System.out.println("Algo deu Errado");
            return;
        }
        ItemCarrinho item = new ItemCarrinho(comida, quantidade);
        comidas.add(item);
        System.out.println(quantidade + " " + comida.getNome() + " Adicionado Ao carrinho");

    }

    public void removerComida(Comida comida) {
        if (comida == null || !comidas.removeIf(c -> c.getComida().equals(comida))) {
            System.out.println("Comida não encontrdada no carrinho");
            return;
        }
        comidas.remove(comida);
        System.out.println("Comida removida no carrinho");

    }

    public void limparCarrinho(){
        comidas.clear();
    }

    public void removerUmaUnidade(Comida comida) {
        Iterator<ItemCarrinho> it = comidas.iterator();

        while (it.hasNext()) {
            ItemCarrinho item = it.next();
            if (item.getComida().equals(comida)) {
                if(item.getQuantidade() > 1) {
                    item.diminuirUmaUnidade();
                }else{
                    it.remove();
                }
                return;
            }
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemCarrinho item : comidas) {
            total += item.calcularCarrinho();
        }
        System.out.printf("Total do carrinho: %.2f\n", total);
        return total;
    }

    public void mostrarCarrinho() {
        System.out.println("CARRINHO \uD83D\uDED2");
        for (ItemCarrinho item : comidas) {
            System.out.println(item.getComida() + " x" + item.getQuantidade());
        }
    }

    public List<ItemCarrinho> getComidas() {
        return List.copyOf(comidas);
    }
}

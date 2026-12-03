package JavaBasico4OrientacaoObjetos;

import java.util.ArrayList;
import java.util.List;

public class Exercicio25 {
    static class ItemPedido {
        private final String produto;
        private final int quantidade;
        private final double precoUnitario;

        ItemPedido(String produto, int quantidade, double precoUnitario) {
            this.produto = produto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }

        double subtotal() {
            return quantidade * precoUnitario;
        }
    }

    static class Pedido {
        private final List<ItemPedido> itens = new ArrayList<>();

        void adicionarItem(String produto, int quantidade, double precoUnitario) {
            itens.add(new ItemPedido(produto, quantidade, precoUnitario));
        }

        double calcularTotal() {
            double total = 0.0;
            for (ItemPedido item : itens) {
                total += item.subtotal();
            }
            return total;
        }
    }

    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.adicionarItem("Mouse", 2, 75.0);
        pedido.adicionarItem("Monitor", 1, 950.0);
        System.out.println("Total do pedido: R$ " + pedido.calcularTotal());
    }
}

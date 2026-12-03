package JavaBasico4OrientacaoObjetos;

public class Exercicio47 {
    sealed interface Comando permits CriarPedido, ConfirmarPagamento, CancelarPedido {
        void executar();
    }

    record CriarPedido(String codigo) implements Comando {
        @Override
        public void executar() {
            System.out.println("Criando pedido " + codigo);
        }
    }

    record ConfirmarPagamento(String codigo) implements Comando {
        @Override
        public void executar() {
            System.out.println("Confirmando pagamento do pedido " + codigo);
        }
    }

    record CancelarPedido(String codigo) implements Comando {
        @Override
        public void executar() {
            System.out.println("Cancelando pedido " + codigo);
        }
    }

    public static void main(String[] args) {
        Comando[] fila = {
                new CriarPedido("P-01"),
                new ConfirmarPagamento("P-01"),
                new CancelarPedido("P-02")
        };

        for (Comando cmd : fila) {
            cmd.executar();
        }
    }
}

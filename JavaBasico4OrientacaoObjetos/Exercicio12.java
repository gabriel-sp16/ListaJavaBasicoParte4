package JavaBasico4OrientacaoObjetos;

public class Exercicio12 {
    static class Produto {
        private final String nome;
        private final double preco;

        Produto(String nome, double preco) {
            if (preco < 0) {
                throw new IllegalArgumentException("Preço não pode ser negativo");
            }
            this.nome = nome;
            this.preco = preco;
        }

        String getNome() {
            return nome;
        }

        double getPreco() {
            return preco;
        }
    }

    public static void main(String[] args) {
        Produto p = new Produto("Teclado Mecânico", 249.90);
        System.out.println(p.getNome() + " - R$ " + p.getPreco());
    }
}

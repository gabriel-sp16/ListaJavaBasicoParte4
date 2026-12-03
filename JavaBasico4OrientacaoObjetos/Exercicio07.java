package JavaBasico4OrientacaoObjetos;

public class Exercicio07 {
    static class Livro {
        String titulo;
        boolean disponivel = true;

        void emprestar() {
            if (disponivel) {
                disponivel = false;
                System.out.println("Livro emprestado: " + titulo);
            } else {
                System.out.println("Livro indisponível: " + titulo);
            }
        }

        void devolver() {
            disponivel = true;
            System.out.println("Livro devolvido: " + titulo);
        }
    }

    public static void main(String[] args) {
        Livro livro = new Livro();
        livro.titulo = "Java Efetivo";
        livro.emprestar();
        livro.emprestar();
        livro.devolver();
        livro.emprestar();
    }
}

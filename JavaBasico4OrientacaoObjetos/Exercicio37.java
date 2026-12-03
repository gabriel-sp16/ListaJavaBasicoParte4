package JavaBasico4OrientacaoObjetos;

public class Exercicio37 {
    sealed interface Resultado permits Sucesso, Erro {
    }

    record Sucesso(String mensagem) implements Resultado {
    }

    record Erro(String motivo) implements Resultado {
    }

    static void exibir(Resultado resultado) {
        switch (resultado) {
            case Sucesso s -> System.out.println("Sucesso: " + s.mensagem());
            case Erro e -> System.out.println("Erro: " + e.motivo());
        }
    }

    public static void main(String[] args) {
        Resultado r1 = new Sucesso("Operação concluída");
        Resultado r2 = new Erro("Saldo insuficiente");
        exibir(r1);
        exibir(r2);
    }
}

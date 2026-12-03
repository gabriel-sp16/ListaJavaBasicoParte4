package JavaBasico4OrientacaoObjetos;

public class Exercicio01 {
    static class Pessoa {
        String nome;
        int idade;
    }

    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        p1.nome = "Lucas";
        p1.idade = 20;

        Pessoa p2 = new Pessoa();
        p2.nome = "Mariana";
        p2.idade = 22;

        System.out.println(p1.nome + " - " + p1.idade + " anos");
        System.out.println(p2.nome + " - " + p2.idade + " anos");
    }
}
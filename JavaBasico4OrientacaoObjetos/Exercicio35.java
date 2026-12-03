package JavaBasico4OrientacaoObjetos;

public class Exercicio35 {
    record Email(String valor) {
        Email {
            if (valor == null || !valor.contains("@")) {
                throw new IllegalArgumentException("E-mail inválido");
            }
        }

        String dominio() {
            return valor.substring(valor.indexOf('@') + 1);
        }
    }

    public static void main(String[] args) {
        Email email = new Email("estudante@faculdade.edu.br");
        System.out.println("E-mail: " + email.valor());
        System.out.println("Domínio: " + email.dominio());
    }
}

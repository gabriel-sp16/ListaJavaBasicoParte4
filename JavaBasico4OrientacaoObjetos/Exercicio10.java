package JavaBasico4OrientacaoObjetos;

public class Exercicio10 {
    enum Turno {
        MANHA,
        TARDE,
        NOITE
    }

    public static void main(String[] args) {
        for (Turno turno : Turno.values()) {
            System.out.println(turno);
        }
    }
}

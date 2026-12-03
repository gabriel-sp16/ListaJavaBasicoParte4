package JavaBasico4OrientacaoObjetos;

public class Exercicio22 {
    static abstract class Veiculo {
        private final String modelo;

        Veiculo(String modelo) {
            this.modelo = modelo;
        }

        String getModelo() {
            return modelo;
        }

        abstract double calcularDiaria(int dias);
    }

    static class Carro extends Veiculo {
        Carro(String modelo) {
            super(modelo);
        }

        @Override
        double calcularDiaria(int dias) {
            return dias * 130.0;
        }
    }

    static class Moto extends Veiculo {
        Moto(String modelo) {
            super(modelo);
        }

        @Override
        double calcularDiaria(int dias) {
            return dias * 65.0;
        }
    }

    public static void main(String[] args) {
        Veiculo v1 = new Carro("Sedan");
        Veiculo v2 = new Moto("Street 250");
        System.out.println(v1.getModelo() + ": R$ " + v1.calcularDiaria(3));
        System.out.println(v2.getModelo() + ": R$ " + v2.calcularDiaria(3));
    }
}

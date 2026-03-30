import java.util.ArrayList;
import java.util.List;

public class Executar {

    double[][] X = {
            {1, 1.5},
            {3, 2}
    };

    int[] Y = {0, 1};

    double a = 0.1; // taxa de aprendizado

    List<Neuronio> criarNeuronio() {
        List<Neuronio> listaNeuronios = new ArrayList<>();

        for (int i = 0; i < 2; i++) {
            double[] pesos = new double[2];

            for (int j = 0; j < pesos.length; j++) {
                pesos[j] = 1 + Math.random() * 4;
            }

            Neuronio n = new Neuronio();
            n.pesos = pesos;
            n.classe = i;

            listaNeuronios.add(n);
        }

        return listaNeuronios;
    }

    //Calcular distância
    double calcularDistancia(double[] x, Neuronio n) {
        double soma = 0;

        for (int j = 0; j < x.length; j++) {
            double diferenca = x[j] - n.pesos[j];
            soma += diferenca * diferenca;
        }

        return Math.sqrt(soma);
    }


    Neuronio melhorNeuronio(List<Neuronio> listaNeuronios, double[] x) {

        double menorDistancia = Double.MAX_VALUE;
        Neuronio melhorNeuronio = null;

        for (int k = 0; k < listaNeuronios.size(); k++) {
            Neuronio n = listaNeuronios.get(k);

            double distancia = calcularDistancia(x, n);

            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                melhorNeuronio = n;
            }
        }

        return melhorNeuronio;
    }

    // Atualizar pesos
    void atualizarPesos(Neuronio bmu, double[] x, int classeReal) {

        for (int j = 0; j < bmu.pesos.length; j++) {

            if (bmu.classe == classeReal) {
                bmu.pesos[j] = bmu.pesos[j] + a * (x[j] - bmu.pesos[j]);
            } else {
                bmu.pesos[j] = bmu.pesos[j] - a * (x[j] - bmu.pesos[j]);
            }
        }
    }


    void treinar() {

        List<Neuronio> listaNeuronios = criarNeuronio();

        int epocas = 10000;

        for (int e = 0; e < epocas; e++) {

            for (int i = 0; i < X.length; i++) {
                //pega a linha
                double[] x = X[i];
                int classeReal = Y[i];

                // encontra o BMU
                Neuronio bmu = melhorNeuronio(listaNeuronios, x);

                // atualiza os pesos
                atualizarPesos(bmu, x, classeReal);
            }

            //diminuir taxa de aprendizado
            a = a * 0.99;
        }


        for (Neuronio n : listaNeuronios) {
            System.out.print("Classe: " + n.classe + " Pesos: ");
            for (double p : n.pesos) {
                System.out.print(p + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Executar e = new Executar();
        e.treinar();
    }
}
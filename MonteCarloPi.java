import java.util.Random;

public class MonteCarloPi {
    public static void main(String[] args) {
       
        Random random = new Random();

        int numPuntos = 100000; 
        int dentroCirculo = 0;   

        
        for (int i = 0; i < numPuntos; i++) {
            double x = -1 + 2 * random.nextDouble();
            double y = -1 + 2 * random.nextDouble();

            
            if (x * x + y * y <= 1) {
                dentroCirculo++;
            }
        }

        
        double piAprox = 4.0 * dentroCirculo / numPuntos;

        
        System.out.println("Número de puntos generados: " + numPuntos);
        System.out.println("Número de puntos dentro del círculo: " + dentroCirculo);
        System.out.println("Aproximación de π con Monte Carlo: " + piAprox);
    }
}

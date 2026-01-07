package ec.edu.espoch.taller_comparacion;

/**
 *
 * @author Ariel Bustos, Vivian Chisag
 */
public class Taller_comparacion {
    public static void main(String[] args) {

        // Medir Algoritmo A
        long InicioA = System.nanoTime();
        for (int i = 0; i < 10; i++) {
            AlgoritmoA(34, 67);
        }
        long FinA = System.nanoTime();
        long TiempoA = FinA - InicioA;

        // Medir Algoritmo B
        long InicioB = System.nanoTime();
        for (int i = 0; i < 10; i++) {
            AlgoritmoB(3, 7);
        }
        long FinB = System.nanoTime();
        long TiempoB = FinB - InicioB;

        // Mostrar resultados
        System.out.println("Resultados de la comparación de algoritmos:");
        System.out.println("-------------------------------------------");
        System.out.println("Tiempo Algoritmo A: " + TiempoA + " nanosegundos");
        System.out.println("Tiempo Algoritmo B: " + TiempoB + " nanosegundos");
    }

    public static int AlgoritmoA(int Dato, int Dato1) {
        if (Dato > Dato1) {
            return Dato;
        } else {
            return Dato1;
        }
    }

    public static int AlgoritmoB(int Dato, int Dato1) {
        return Dato > Dato1 ? Dato : Dato1;
    }
}

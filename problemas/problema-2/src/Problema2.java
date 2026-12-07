import java.util.Scanner;

/**
 * Propósito: Módulo Geométrico-Vectorial que calcula los incrementos en los ejes X y Y
 *            y la magnitud del vector que resulto entre dos puntos en un plano 2D.
 * Entradas:  x1, y1 (double: coordenadas del punto inicial P1)
 *            x2, y2 (double: coordenadas del punto final P2)
 * Salidas:   Incremento en X  incremento en Y  y magnitud del vector (d).
 */
public class Problema2 {

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

        System.out.println("******************************");
        System.out.println("2. MODULO GEOMETRICO VECTORIAL");
        System.out.println("******************************");

        // Ingreso de coordenadas P1
        System.out.print("Ingresa la coordenada x para P1: ");
        double x1 = scanner.nextDouble();
        System.out.print("Ingresa la coordenada y para P1: ");
        double y1 = scanner.nextDouble();

        // Ingreso de coordenadas P2
        System.out.print("Ingresa la coordenada x para P2: ");
        double x2 = scanner.nextDouble();
        System.out.print("Ingresa la coordenada y para P2: ");
        double y2 = scanner.nextDouble();

        // Calcular incrementos
        double increX = x2 - x1;
        double increY = y2 - y1;

        // Calcular magnitud del vector (Teorema de Pitágoras)
        double distancia = Math.sqrt(Math.pow(increX, 2) + Math.pow(increY, 2));

        // Resultados
        System.out.println("\n*** RESULTADOS ***");
        System.out.printf("Punto 1: (%.2f, %.2f)%n", x1, y1);
        System.out.printf("Punto 2: (%.2f, %.2f)%n", x2, y2);
        System.out.printf("Incremento en X (dx): %.2f%n", increX);
        System.out.printf("Incremento en Y (dy): %.2f%n", increY);
        System.out.printf("La distancia entre los dos puntos / Magnitud del vector es: %.4f%n", distancia);

        scanner.close();
    }
    
}

import java.util.Scanner;

/**
 * Problema 1: Módulo Financiero de Impuestos Educativos.
 * Evalúa proposiciones lógicas p (estudiante) y q (equipo educativo)
 * para determinar la tasa de impuesto aplicable (0%, 8% o 16%).
 */
public class Problema1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("**************************");
        System.out.println("1. MODULO FINANCIERO ");
        System.out.println("**************************");

        // Lectura y validación del precio base
        System.out.print("Ingresa el precio base del producto : $");
        if (!scanner.hasNextDouble()) {
            System.out.println("Error: Debes ingresar un valor válido.");
            scanner.close();
            return;
        }
        double precioB = scanner.nextDouble();

        if (precioB < 0) {
            System.out.println("Error: El precio base no puede ser menor a 0.");
            scanner.close();
            return;
        }

        // Lectura y validación de proposiciones lógicas (1 o 0)
        System.out.println("\nPROPOSICIONES LOGICAS ");
        System.out.print("p: ¿El comprador es estudiante acreditado? (1 = Verdadero / 0 = Falso): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Error: Ingresa unicamente 1 o 0.");
            scanner.close();
            return;
        }
        int inputP = scanner.nextInt();

        System.out.print("q: ¿El equipo es del catalogo educativo? (1 = Verdadero / 0 = Falso): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Error: Ingresa únicamente 1 o 0.");
            scanner.close();
            return;
        }
        int inputQ = scanner.nextInt();

        if ((inputP != 0 && inputP != 1) || (inputQ != 0 && inputQ != 1)) {
            System.out.println("Error: Los valores lógicos deben ser 1 o 0.");
            scanner.close();
            return;
        }

        // Conversión de enteros (1/0) a valores booleanos
        boolean p = (inputP == 1);
        boolean q = (inputQ == 1);

        double porcentajeImp;
        String politicaFiscal;

        // Evaluación lógica de reglas de negocio:
        // p && q -> 0% | p ^ q (XOR) -> 8% | !p && !q -> 16%
        if (p && q) {
            porcentajeImp = 0.00;
            politicaFiscal = "Exención Total de Impuesto (Tasa 0%)";
        } else if (p ^ q) {
            porcentajeImp = 0.08;
            politicaFiscal = "Impuesto Reducido (Tasa 8%)";
        } else {
            porcentajeImp = 0.16;
            politicaFiscal = "Impuesto General (Tasa 16%)";
        }

        // Cálculos financieros
        double montoImp = precioB * porcentajeImp;
        double totalPagar = precioB + montoImp;

        // Salida de resultados formateada
        System.out.println("\n**** DICTAMEN FISCAL Y FINANCIERO ****");
        System.out.printf("Precio Base del equipo: $%.2f%n", precioB);
        System.out.println("Proposición p (estudiante): " + (p ? "1 (Verdadero)" : "0 (Falso)"));
        System.out.println("Proposición q (educativo): " + (q ? "1 (Verdadero)" : "0 (Falso)"));
        System.out.println("Política aplicada: " + politicaFiscal);
        System.out.printf("Monto de impuesto: $%.2f%n", montoImp);
        System.out.printf("TOTAL A PAGAR: $%.2f%n", totalPagar);

        scanner.close();
    }
}
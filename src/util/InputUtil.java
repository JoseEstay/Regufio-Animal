package util;


import java.util.Scanner;

public class InputUtil {
    private static Scanner scanner = new Scanner(System.in);

    // Método que RefugioService está intentando usar
    public static int leerInt() {
        while (!scanner.hasNextInt()) {
            System.out.println("Por favor, ingrese un número válido.");
            scanner.next(); // Limpiar el buffer
        }
        int numero = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea
        return numero;
    }
}
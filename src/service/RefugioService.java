package service;

import model.Cliente;
import util.InputUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RefugioService {

    private List<Cliente> clientes = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== REFUGIO ANIMAL ===");
            System.out.println("1) Crear cliente");
            System.out.println("2) Registrar mascota");
            System.out.println("3) Ver clientes y mascotas");
            System.out.println("0) Salir");

            int op = InputUtil.leerInt();

            switch (op) {
                case 1 -> crearCliente();
                case 2 -> registrarMascota();
                case 3 -> mostrarDatos();
                case 0 -> salir = true;
                default -> System.out.println("Opción inválida");
            }
        }
    }
}


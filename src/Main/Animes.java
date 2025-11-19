package Main;

import java.util.Scanner;

public class Animes {

    // Lista de animes y votos
    static String[] animes = {
        "Solo Leveling",
        "Las Quintillizas",
        "Attack on Titan",
        "Jujutsu Kaisen",
        "Solo leveling",
        "Las 100 novias de Rentaro",
        "Haikyuu..!"
    };

    static int[] votos = new int[animes.length];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int j;

        do {
            System.out.println("--- Bienvenido a la lista de los mejores animes ---");
            System.out.println("--- Elige una de las siguientes opciones ----\n"
                    + "1.- Cliente\n"
                    + "2.- Administrador\n"
                    + "3.- Salir");
            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    cliente(scanner);
                    break;
                case 2:
                    administrador(scanner);
                    break;
                case 3:
                    System.out.println("Gracias por usar el sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

            System.out.println("¿Deseas volver al menú principal?\n1.- Sí\n2.- No");
            j = scanner.nextInt();

        } while (j != 2);

        scanner.close();
    }

    private static void administrador(Scanner scanner) {
        System.out.println("Bienvenido administrador, ¿qué desea hacer?\n"
                + "1.- Revisar votaciones de la semana\n"
                + "2..- Salir");
        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Votaciones actuales:");
                for (int i = 0; i < animes.length; i++) {
                    System.out.println(animes[i] + ": " + votos[i] + " votos");
                }
                break;
            case 2:
                System.out.println("Saliendo del modo administrador...");
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void cliente(Scanner scanner) {
        System.out.println("--- Bienvenido Cliente ---");
        System.out.println("¿Desea votar?\n1.- Sí\n2.- No");
        int cliente = scanner.nextInt();

        if (cliente == 1) {
            System.out.println("Animes disponibles para votar:");
            for (int i = 0; i < animes.length; i++) {
                System.out.println((i + 1) + ". " + animes[i]);
            }

            System.out.print("Elige el número del anime que deseas votar: ");
            int voto = scanner.nextInt();

            if (voto >= 1 && voto <= animes.length) {
                votos[voto - 1]++;
                System.out.println("¡Gracias por tu voto!");
            } else {
                System.out.println("Opción inválida.");
            }
        } else {
            System.out.println("Gracias por visitar.");
        }
    }
}

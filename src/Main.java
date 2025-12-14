import manager.Manager;
import models.Film;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Manager manager = new Manager();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n==============================");
            System.out.println("       MENU PRINCIPAL");
            System.out.println("==============================");
            System.out.println("1. Listar todas las películas");
            System.out.println("2. Buscar película por ID");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    List<Film> films = manager.getAllFilms();
                    for (Film f : films) {
                        System.out.println(f);
                    }
                    break;

                case 2:
                    System.out.print("Ingrese ID de la película: ");
                    int id = sc.nextInt();
                    Film film = manager.getFilmById(id);

                    if (film != null) {
                        System.out.println("\nPelícula encontrada:");
                        System.out.println(film);
                    } else {
                        System.out.println("\nNo existe una película con ese ID.");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}

package org.example;

import java.util.Scanner;

public class BuscarPorAutor {
    public static void buscar(Libreria libreria, Scanner sc) {
        System.out.print("Introduce el nombre del autor: ");
        String autor = sc.nextLine();
        boolean encontrado = false;

        System.out.println("Libros de " + autor + ": ");
        for (Libro libro : libreria.getLibros()) {
            if (libro.getAutor().equalsIgnoreCase(autor)) {
                System.out.println("- " + libro.getTitulo());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se han encontrado libros de ese autor.");
        }
    }
}


package org.example;

import java.util.Scanner;

public class AniadirLibro {
    public static void aniadir(Libreria libreria, Scanner teclado) {
        System.out.println("Añadir Nuevo libro:");
        System.out.print("Autor: ");
        String autor = teclado.nextLine();
        System.out.print("Título: ");
        String titulo = teclado.nextLine();
        System.out.print("Editorial: ");
        String editorial = teclado.nextLine();
        System.out.print("ISBN: ");
        String isbn = teclado.nextLine();
        System.out.print("Precio: ");
        double precio = teclado.nextDouble();

        Libro nuevo = new Libro(autor, titulo, editorial, isbn, precio);
        libreria.getLibros().add(nuevo);
    }
}

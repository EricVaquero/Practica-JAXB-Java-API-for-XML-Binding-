package org.example;

public class MostrarTitulos {
    public static void mostrarTitulos(Libreria libreria) {
        System.out.println("Titulos de los libros:");

        for (int i = 0; i < libreria.getLibros().size(); i++) {
            Libro libro = libreria.getLibros().get(i);
            System.out.println("- " + libro.getTitulo());
        }
    }
}

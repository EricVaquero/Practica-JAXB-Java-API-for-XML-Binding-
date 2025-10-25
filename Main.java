package org.example;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

import java.io.File;
import java.util.Scanner;

import static org.example.MostrarTitulos.mostrarTitulos;

public class Main {
    public static void main(String[] args) throws JAXBException {

        Libreria lib = new Libreria("Las hojas", "sitio");
        lib.getLibros().add(new Libro("Cervantes", "Quijote", "coisa", "134134", 7.5));
        lib.getLibros().add(new Libro("Fernando de Rojas", "La Celestina", "Anaya", "345843", 8.4));

        JAXBContext contexto = JAXBContext.newInstance(Libreria.class);

        // Marshalling --> objetos JAVA a XML
        Marshaller m = contexto.createMarshaller();
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        System.out.println("generando xml...");
        m.marshal(lib, new File("libreria.xml"));
        m.marshal(lib, System.out);

        System.out.println("\nleemos el XML...");
        Unmarshaller um = contexto.createUnmarshaller();
        Libreria libreriaGetafe = (Libreria) um.unmarshal(new File("libreria.xml"));

        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ LIBRERÍA ---");
            System.out.println("1. Mostrar títulos de los libros");
            System.out.println("2. Buscar libros por autor");
            System.out.println("3. Añadir nuevo libro al XML");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1 -> mostrarTitulos(libreriaGetafe);
                case 2 -> BuscarPorAutor.buscar(libreriaGetafe, teclado);
                case 3 -> { AniadirLibro.aniadir(libreriaGetafe, teclado);
                    m.marshal(libreriaGetafe, new File("libreria.xml"));
                    System.out.println("Libro añadido y guardado correctamente.");
                }
                case 4 -> System.out.println("Cerrando Programa...");
                default -> System.out.println("Por favor, elige una opción valida (1-4)");
            }
        } while (opcion != 4);

        teclado.close();
    }
}

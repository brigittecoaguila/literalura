package com.alura.literalura.cli;

import com.alura.literalura.model.Author;
import com.alura.literalura.model.Book;
import com.alura.literalura.service.CatalogService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;
import java.util.Set;

@Component
public class ConsoleApp implements CommandLineRunner {

    private final CatalogService catalogService;

    public ConsoleApp(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            printMenu();
            String option = sc.nextLine().trim();

            switch (option) {
                case "1" -> buscarYRegistrar(sc);
                case "2" -> listarLibros();
                case "3" -> listarAutores();
                case "4" -> listarAutoresVivos(sc);
                case "5" -> listarLibrosPorIdioma(sc);
                case "0" -> {
                    System.out.println("¡Hasta luego!");
                    return;
                }
                default -> System.out.println("Opción inválida. Intente de nuevo.");
            }
            System.out.println();
            System.out.println("Presione ENTER para continuar...");
            sc.nextLine();
        }
    }

    private void printMenu() {
        System.out.println("===== LiterAlura =====");
        System.out.println("1) Buscar libro por título (API) y registrar");
        System.out.println("2) Listar libros registrados");
        System.out.println("3) Listar autores registrados");
        System.out.println("4) Listar autores vivos en un año");
        System.out.println("5) Listar libros por idioma (ES/EN/FR/PT)");
        System.out.println("0) Salir");
        System.out.print("Elija una opción: ");
    }

    private void buscarYRegistrar(Scanner sc) {
        System.out.print("Ingrese el título a buscar: ");
        String q = sc.nextLine().trim();
        if (q.isBlank()) {
            System.out.println("Debe ingresar un texto.");
            return;
        }
        var opt = catalogService.searchAndSaveByTitle(q);
        if (opt.isEmpty()) {
            System.out.println("Libro no encontrado en la API.");
        } else {
            Book b = opt.get();
            System.out.println("Registrado/Existente:");
            System.out.println(b);
            if (b.getAuthors().isEmpty()) {
                System.out.println("Autor: (desconocido)");
            } else {
                System.out.println("Autores:");
                b.getAuthors().forEach(a -> System.out.println(" - " + a));
            }
        }
    }

    private void listarLibros() {
        List<Book> books = catalogService.listAllBooks();
        if (books.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }
        System.out.println("Libros:");
        for (Book b : books) {
            System.out.println("• " + b);
        }
    }

    private void listarAutores() {
        var authors = catalogService.listAllAuthors();
        if (authors.isEmpty()) {
            System.out.println("No hay autores registrados.");
            return;
        }
        System.out.println("Autores:");
        for (Author a : authors) {
            System.out.println("• " + a);
        }
    }

    private void listarAutoresVivos(Scanner sc) {
        System.out.print("Ingrese el año (ej. 1600): ");
        String s = sc.nextLine().trim();
        try {
            int year = Integer.parseInt(s);
            Set<Author> alive = catalogService.listAuthorsAliveIn(year);
            if (alive.isEmpty()) {
                System.out.println("No se encontraron autores vivos en ese año.");
                return;
            }
            System.out.println("Autores vivos en " + year + ":");
            alive.forEach(a -> System.out.println("• " + a));
        } catch (NumberFormatException e) {
            System.out.println("Año inválido.");
        }
    }

    private void listarLibrosPorIdioma(Scanner sc) {
        System.out.print("Ingrese el código de idioma (ES/EN/FR/PT): ");
        String code = sc.nextLine().trim().toUpperCase();
        if (code.isBlank()) {
            System.out.println("Debe ingresar un idioma.");
            return;
        }
        var books = catalogService.listBooksByLanguage(code);
        if (books.isEmpty()) {
            System.out.println("No hay libros en ese idioma.");
            return;
        }
        System.out.println("Libros en " + code + ":");
        books.forEach(b -> System.out.println("• " + b));
    }
}

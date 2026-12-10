package org.example;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final LibroDAO dao = new LibroDAO();

    public static void main(String[] args) {
        String opcion;
        do {
            System.out.println("\n1. Insertar  2. Listar  3. Buscar  4. Modificar  5. Eliminar  0. Salir");
            opcion = pedir("Opción");
            try {
                switch (opcion) {
                    case "1" -> insertar();
                    case "2" -> listar();
                    case "3" -> buscar();
                    case "4" -> modificar();
                    case "5" -> eliminar();
                    case "0" -> System.out.println("Adiós");
                    default -> System.out.println("Opción no válida");
                }
            } catch (SQLException e) {
                if ("23505".equals(e.getSQLState())) {
                    System.out.println("Error: ya existe un libro con ese ISBN");
                } else {
                    System.out.println("Error de base de datos: " + e.getMessage());
                }
            }
        } while (!opcion.equals("0"));
    }

    private static void insertar() throws SQLException {
        String isbn = obligatorio("ISBN");
        String titulo = obligatorio("Título");
        String autor = obligatorio("Autor");
        String editorial = pedir("Editorial (Enter para omitir)");
        Integer anno = numero("Año (Enter para omitir)", true);
        int ejemplares = ejemplares();
        dao.insertar(new Libro(isbn, titulo, autor,
                editorial.isEmpty() ? null : editorial, anno, ejemplares));
        System.out.println("Libro insertado");
    }

    private static void listar() throws SQLException {
        List<Libro> libros = dao.listar();
        if (libros.isEmpty()) System.out.println("No hay libros");
        libros.forEach(System.out::println);
    }

    private static void buscar() throws SQLException {
        Libro l = dao.buscar(obligatorio("ISBN"));
        System.out.println(l == null ? "No existe ningún libro con ese ISBN" : l);
    }

    private static void modificar() throws SQLException {
        String isbn = obligatorio("ISBN");
        if (dao.buscar(isbn) == null) {
            System.out.println("No existe ningún libro con ese ISBN");
            return;
        }
        String que = pedir("¿Qué modificar? 1. Título  2. Ejemplares");
        boolean ok;
        if (que.equals("1")) {
            ok = dao.modificarTitulo(isbn, obligatorio("Nuevo título"));
        } else if (que.equals("2")) {
            ok = dao.modificarEjemplares(isbn, ejemplares());
        } else {
            System.out.println("Opción no válida");
            return;
        }
        System.out.println(ok ? "Libro modificado" : "No se ha modificado nada");
    }

    private static void eliminar() throws SQLException {
        boolean ok = dao.eliminar(obligatorio("ISBN"));
        System.out.println(ok ? "Libro eliminado" : "No existe ningún libro con ese ISBN");
    }

    private static String pedir(String texto) {
        System.out.print(texto + ": ");
        return sc.nextLine().trim();
    }

    private static String obligatorio(String texto) {
        String s = pedir(texto);
        while (s.isEmpty()) s = pedir(texto + " (obligatorio)");
        return s;
    }

    private static Integer numero(String texto, boolean opcional) {
        while (true) {
            String s = pedir(texto);
            if (s.isEmpty() && opcional) return null;
            try {
                return Integer.valueOf(s);
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número entero");
            }
        }
    }

    private static int ejemplares() {
        int n = numero("Ejemplares", false);
        while (n < 0) n = numero("Ejemplares (0 o más)", false);
        return n;
    }
}

package org.example;

public record Libro(String isbn, String titulo, String autor,
                    String editorial, Integer anno, int ejemplares) {
}

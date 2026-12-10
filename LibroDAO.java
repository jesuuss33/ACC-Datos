package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {

    // (edicion).campo accede a un atributo del tipo compuesto
    private static final String SELECT =
            "SELECT isbn, titulo, autor, (edicion).editorial AS editorial, "
            + "(edicion).anno AS anno, ejemplares FROM libros";

    public void insertar(Libro l) throws SQLException {
        String sql = "INSERT INTO libros (isbn, titulo, autor, edicion, ejemplares) "
                + "VALUES (?, ?, ?, ROW(?, ?)::datos_edicion, ?)";
        escribir(sql, l.isbn(), l.titulo(), l.autor(), l.editorial(), l.anno(), l.ejemplares());
    }

    public boolean modificarTitulo(String isbn, String titulo) throws SQLException {
        return escribir("UPDATE libros SET titulo = ? WHERE isbn = ?", titulo, isbn) > 0;
    }

    public boolean modificarEjemplares(String isbn, int ejemplares) throws SQLException {
        return escribir("UPDATE libros SET ejemplares = ? WHERE isbn = ?", ejemplares, isbn) > 0;
    }

    public boolean eliminar(String isbn) throws SQLException {
        return escribir("DELETE FROM libros WHERE isbn = ?", isbn) > 0;
    }

    public List<Libro> listar() throws SQLException {
        return consultar(SELECT + " ORDER BY titulo");
    }

    public Libro buscar(String isbn) throws SQLException {
        List<Libro> res = consultar(SELECT + " WHERE isbn = ?", isbn);
        return res.isEmpty() ? null : res.get(0);
    }

    // Todas las escrituras: commit si va bien, rollback si falla
    private int escribir(String sql, Object... params) throws SQLException {
        try (Connection con = Conexion.abrir()) {
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                rellenar(ps, params);
                int filas = ps.executeUpdate();
                con.commit();
                return filas;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    private List<Libro> consultar(String sql, Object... params) throws SQLException {
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            rellenar(ps, params);
            try (ResultSet rs = ps.executeQuery()) {
                List<Libro> libros = new ArrayList<>();
                while (rs.next()) {
                    libros.add(new Libro(rs.getString("isbn"), rs.getString("titulo"),
                            rs.getString("autor"), rs.getString("editorial"),
                            rs.getObject("anno", Integer.class), rs.getInt("ejemplares")));
                }
                return libros;
            }
        }
    }

    private void rellenar(PreparedStatement ps, Object[] params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }
}

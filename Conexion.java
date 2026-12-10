package org.example;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexion {
    public static Connection abrir() throws SQLException {
        Properties p = new Properties();
        try (InputStream in = new FileInputStream("db.properties")) {
            p.load(in);
        } catch (IOException e) {
            throw new SQLException("No se puede leer db.properties", e);
        }
        Connection con = DriverManager.getConnection(
                p.getProperty("url"), p.getProperty("user"), p.getProperty("password"));
        con.setAutoCommit(false);
        return con;
    }
}

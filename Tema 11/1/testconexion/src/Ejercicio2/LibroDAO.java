package Ejercicio2;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {
    public void crearTabla() {
        String sql = "CREATE TABLE IF NOT EXISTS Libros (id_libro INTEGER PRIMARY KEY AUTOINCREMENT, titulo TEXT, autor TEXT, anio INTEGER)";
        try (Connection conn = BibliotecaSQlite.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertar(Libro libro) {
        String sql = "INSERT INTO Libros (titulo, autor, anio) VALUES (?, ?, ?)";
        try (Connection conn = BibliotecaSQlite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, libro.getTitulo());
            pstmt.setString(2, libro.getAutor());
            pstmt.setInt(3, libro.getAnio());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Libro> obtenerTodas() {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT * FROM Libros";
        try (Connection conn = BibliotecaSQlite.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                libros.add(new Libro(rs.getInt("id_libro"), rs.getString("titulo"), rs.getString("autor"),rs.getInt("anio")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return libros;
    }

    public void actualizar( String titulo,  String autor, int anio ) {
        String sql = "UPDATE libros SET titulo = ?, autor = ? WHERE anio = ?";
        try (Connection conn = BibliotecaSQlite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, titulo);
            pstmt.setString(2, autor);
            pstmt.setInt(3, anio);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void eliminar(int id_libro) {
        String sql = "DELETE FROM Libros WHERE id_libro = ?";
        try (Connection conn = BibliotecaSQlite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id_libro);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

package Repositorio;

import Config.ConexionSQLite;
import Modelo.Alumno;
import Modelo.Asignatura;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AsignaturaDAO {
    public void crearTabla() {
        String sql = "CREATE TABLE IF NOT EXISTS Asignatura (id_Asignatura INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT)";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertarAsignatura(Asignatura asignatura) {
        String sql = "INSERT INTO Asignatura (nombre) VALUES ( ?)";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, asignatura.getNombre());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void MostrarAsignaturas() {
        String sql = "SELECT * FROM Asignatura";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
               System.out.println("ID: " + (rs.getInt("id_Asignatura")+ " - " + rs.getString("nombre")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

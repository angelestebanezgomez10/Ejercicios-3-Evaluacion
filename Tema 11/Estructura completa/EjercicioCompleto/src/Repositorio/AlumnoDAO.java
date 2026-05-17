package Repositorio;

import Config.ConexionSQLite;
import Modelo.Alumno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class AlumnoDAO {
    public void crearTabla() {
        String sql = "CREATE TABLE IF NOT EXISTS Alumno (id_Alumno INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT, edad INTEGER)";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertarAlumno(Alumno alumno) {
        String sql = "INSERT INTO Alumno (nombre,edad) VALUES ( ?, ?)";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, alumno.getNombre());
            pstmt.setInt(2, alumno.getEdad());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Alumno> MostrarRegistros() {
        ArrayList<Alumno> Alumno = new ArrayList<>();
        String sql = "SELECT * FROM Alumno";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Alumno.add(new Alumno(rs.getInt("id_Alumno"), rs.getString("nombre"),rs.getInt("edad")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Alumno;
    }
}

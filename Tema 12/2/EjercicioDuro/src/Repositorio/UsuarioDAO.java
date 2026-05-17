package Repositorio;

import Conexiones.ConexionSQLite;

import java.sql.*;
import java.util.ArrayList;

public class UsuarioDAO {
    public boolean esUsuarioCorrecto(String usuario, String password) {
        int cont = 0;
        String sql = "SELECT * FROM Tabla_Usuarios WHERE usuario ='"+ usuario + "'and password='"+ password +"';";
        try (Connection conn = ConexionSQLite.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
            cont ++;
            }
            if (cont>=1) {
                return true;
            }
            else  {
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void insertarUsuario ( String usuario, String password) {
        String sql = "INSERT INTO Tabla_Usuarios (usuario,password) VALUES ( ?, ?)";
        try (Connection conn = ConexionSQLite.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, usuario);
            pstmt.setString(2, password);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}



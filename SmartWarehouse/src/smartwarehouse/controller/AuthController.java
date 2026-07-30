package smartwarehouse.controller;

import smartwarehouse.model.Usuario;
import smartwarehouse.util.ConexionBD;
import smartwarehouse.util.SecurityUtil;
import java.sql.*;

public class AuthController {
    public Usuario autenticar(String u, String p) {
        // Traemos el nombre_completo en la posición 3
        String sql = "SELECT id_usuario, username, nombre_completo, password_hash, rol FROM usuario WHERE username = ? AND password_hash = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, u);
            stmt.setString(2, SecurityUtil.hashSHA256(p)); 
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                // Instanciamos con los 5 datos de la BD
                return new Usuario(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5));
            }
        } catch (SQLException e) { System.err.println(e.getMessage()); }
        return null;
    }
}
package smartwarehouse.controller;

import smartwarehouse.model.Proveedor;
import smartwarehouse.util.ConexionBD;
import smartwarehouse.util.ValidadorSeguridad;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProveedorController {
    public List<Proveedor> listar() {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "SELECT id_proveedor, nombre_empresa, contacto, telefono, email FROM proveedor";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Proveedor(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), ""));
            }
        } catch (SQLException e) {}
        return lista;
    }

    public void guardar(int id, String n, String r, String t, String e, String d) {
        if (!ValidadorSeguridad.validarRUC(r)) throw new IllegalArgumentException("RUC inválido (13 dígitos).");
        
        String sql = "INSERT INTO proveedor (nombre_empresa, contacto, telefono, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, n); stmt.setString(2, r); stmt.setString(3, t); stmt.setString(4, e);
            stmt.executeUpdate();
        } catch (SQLException ex) {}
    }
}
package smartwarehouse.controller;

import smartwarehouse.model.Producto;
import smartwarehouse.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoController {
    public List<Producto> obtenerTodos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT id_producto, nombre_producto, descripcion, precio_unitario, stock, stock_minimo, id_proveedor FROM producto";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Producto(rs.getInt("id_producto"), rs.getString("nombre_producto"), rs.getString("descripcion"), rs.getDouble("precio_unitario"), rs.getInt("stock"), rs.getInt("stock_minimo"), rs.getInt("id_proveedor")));
            }
        } catch (SQLException e) { System.err.println(e.getMessage()); }
        return lista;
    }

    public boolean registrar(int id, String n, String c, double p, int sA, int sM, int pId) {
        String nombreLimpio = n.replaceAll("\\s+", " ").trim();
        String sql = "INSERT INTO producto (nombre_producto, descripcion, precio_unitario, stock, stock_minimo, id_proveedor) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nombreLimpio); stmt.setString(2, c); stmt.setDouble(3, p);
            stmt.setInt(4, sA); stmt.setInt(5, sM); stmt.setInt(6, pId);
            stmt.executeUpdate(); return true;
        } catch (SQLException e) { return false; }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM producto WHERE id_producto = ?";
        try (Connection conn = ConexionBD.obtenerConexion(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id); stmt.executeUpdate();
        } catch (SQLException e) {}
    }
}
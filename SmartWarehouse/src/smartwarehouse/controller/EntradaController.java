package smartwarehouse.controller;

import smartwarehouse.model.*;
import smartwarehouse.util.ConexionBD;
import java.sql.*;
import java.util.List;

public class EntradaController {
    public List<Producto> listarProductos() { return new ProductoController().obtenerTodos(); }
    public List<Proveedor> listarProveedores() { return new ProveedorController().listar(); }

    public void registrarEntrada(int idMov, Producto prod, Proveedor prov, int cant, String obs) {
        // CORRECCIÓN: Se usa la tabla 'historial' según el informe técnico
        String sqlHist = "INSERT INTO historial (id_producto, tipo_movimiento, cantidad, usuario) VALUES (?, 'ENTRADA', ?, 'BODEGA')";
        String sqlStock = "UPDATE producto SET stock = stock + ? WHERE id_producto = ?";

        try (Connection conn = ConexionBD.obtenerConexion()) {
            conn.setAutoCommit(false); // Transacción segura
            try (PreparedStatement stmtH = conn.prepareStatement(sqlHist)) {
                stmtH.setInt(1, prod.getId()); stmtH.setInt(2, cant); stmtH.executeUpdate();
            }
            try (PreparedStatement stmtS = conn.prepareStatement(sqlStock)) {
                stmtS.setInt(1, cant); stmtS.setInt(2, prod.getId()); stmtS.executeUpdate();
            }
            conn.commit();
        } catch (SQLException e) { System.err.println(e.getMessage()); }
    }
}
package smartwarehouse.controller;

import smartwarehouse.model.*;
import smartwarehouse.util.ConexionBD;
import smartwarehouse.util.StockNotifier;
import java.sql.*;
import java.util.List;

public class MovimientoController {
    public List<Producto> listarProductos() { return new ProductoController().obtenerTodos(); }

    public void registrarSalida(int idMov, Producto prod, int cant, String motivo, Usuario u) throws Exception {
        if (cant > prod.getStockActual()) throw new Exception("Cantidad supera el stock disponible.");

        String sqlHist = "INSERT INTO historial (id_producto, tipo_movimiento, cantidad, usuario) VALUES (?, 'SALIDA', ?, ?)";
        String sqlStock = "UPDATE producto SET stock = stock - ? WHERE id_producto = ?";

        try (Connection conn = ConexionBD.obtenerConexion()) {
            conn.setAutoCommit(false);
            try (PreparedStatement stmtH = conn.prepareStatement(sqlHist)) {
                stmtH.setInt(1, prod.getId()); stmtH.setInt(2, cant); stmtH.setString(3, u.getUsername());
                stmtH.executeUpdate();
            }
            try (PreparedStatement stmtS = conn.prepareStatement(sqlStock)) {
                stmtS.setInt(1, cant); stmtS.setInt(2, prod.getId()); stmtS.executeUpdate();
            }
            conn.commit();
            
            synchronized (StockNotifier.lock) {
                StockNotifier.lock.notifyAll();
            }
            
        } catch (SQLException e) { throw new Exception("Error al despachar."); }
    }
}
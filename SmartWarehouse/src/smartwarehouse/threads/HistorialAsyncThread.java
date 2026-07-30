package smartwarehouse.threads;

import javax.swing.table.DefaultTableModel;
import smartwarehouse.util.ConexionBD;
import java.sql.*;

public class HistorialAsyncThread extends Thread {
    private DefaultTableModel modelo;

    // Recibe el modelo de la tabla de la vista para actualizarlo en segundo plano
    public HistorialAsyncThread(DefaultTableModel modelo) {
        this.modelo = modelo;
    }

    @Override
    public void run() {
     
        String sql = "SELECT h.id_historial, p.nombre_producto, h.tipo_movimiento, h.cantidad, h.fecha_transaccion, h.usuario " +
                     "FROM historial h " +
                     "JOIN producto p ON h.id_producto = p.id_producto " +
                     "ORDER BY h.fecha_transaccion DESC";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Limpiamos la tabla antes de cargar los nuevos datos
            modelo.setRowCount(0);

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getInt("id_historial"),
                    rs.getString("nombre_producto"),
                    rs.getString("tipo_movimiento"),
                    rs.getInt("cantidad"),
                    rs.getString("fecha_transaccion"),
                    rs.getString("usuario")
                });
            }
        } catch (SQLException e) {
            System.err.println("Error en Thread 2 (Carga Historial): " + e.getMessage());
        }
    }
}
package smartwarehouse.dao;

import smartwarehouse.util.ConexionBD;
import java.sql.*;

public class DashboardDAO {
    // Calcula cuánto dinero tiene Bastipan invertido en mercancía
    public double calcularValorTotalInventario() {
        String sql = "SELECT SUM(stock * precio_unitario) as total FROM producto";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException e) {
            System.err.println("Error calculando dashboard: " + e.getMessage());
        }
        return 0.0;
    }
}
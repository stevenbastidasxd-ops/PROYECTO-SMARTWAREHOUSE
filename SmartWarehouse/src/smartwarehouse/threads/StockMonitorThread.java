package smartwarehouse.threads;

import smartwarehouse.util.ConexionBD;
import smartwarehouse.util.StockNotifier;
import smartwarehouse.whatsapp.WhatsAppService;
import java.sql.*;

public class StockMonitorThread extends Thread {
    private boolean alertaEnviada = false;

    @Override
    public void run() {
        verificarStock(); 
        while (true) {
            synchronized (StockNotifier.lock) {
                try {
                    StockNotifier.lock.wait(); 
                    verificarStock(); 
                } catch (InterruptedException e) { break; }
            }
        }
    }

    private void verificarStock() {
        String sql = "SELECT nombre_producto, stock, stock_minimo FROM producto WHERE stock <= stock_minimo";
        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            boolean hayStockBajo = false;
            StringBuilder msj = new StringBuilder("⚠️ ALERTA BASTIPAN: Insumos críticos:\n");
            
            while (rs.next()) {
                hayStockBajo = true;
                msj.append("- ").append(rs.getString("nombre_producto")).append(" (Stock: ").append(rs.getInt("stock")).append(")\n");
            }

            if (hayStockBajo && !alertaEnviada) {
                WhatsAppService.enviarMensaje(msj.toString());
                alertaEnviada = true;
            } else if (!hayStockBajo) {
                alertaEnviada = false; 
            }
        } catch (Exception e) { System.err.println("Error monitor: " + e.getMessage()); }
    }
}
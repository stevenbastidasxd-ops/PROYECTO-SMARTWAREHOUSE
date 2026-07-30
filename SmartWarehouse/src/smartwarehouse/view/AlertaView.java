package smartwarehouse.view;

import javax.swing.*; 
import javax.swing.table.DefaultTableModel; 
import java.awt.*;
import smartwarehouse.controller.ProductoController; 
import smartwarehouse.model.Producto;

public class AlertaView extends JFrame {
    private static final long serialVersionUID = 1L;

    public AlertaView() {
        setTitle("Alertas de Stock"); setSize(550, 350); setLocationRelativeTo(null); setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        DefaultTableModel mod = new DefaultTableModel(new Object[]{"Producto","Stock Actual","Stock Mínimo"}, 0);
        JTable tab = new JTable(mod); 
        add(new JScrollPane(tab), BorderLayout.CENTER);
        
        for(Producto p: new ProductoController().obtenerTodos()) {
            if(p.getStockActual() <= p.getStockMinimo()) {
                mod.addRow(new Object[]{p.getNombre(), p.getStockActual(), p.getStockMinimo()});
            }
        }
    }
}
package smartwarehouse.view;

import javax.swing.*; 
import javax.swing.table.*; 
import java.awt.*;
import smartwarehouse.controller.ProductoController; 
import smartwarehouse.model.Producto;

public class ReporteView extends JFrame {
    private static final long serialVersionUID = 1L;

    public ReporteView() {
        setTitle("Reporte General"); setSize(650, 450); setLocationRelativeTo(null); setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        DefaultTableModel mod = new DefaultTableModel(new Object[]{"Producto","Stock","Estado"}, 0);
        JTable tab = new JTable(mod); 
        add(new JScrollPane(tab), BorderLayout.CENTER);
        
        tab.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
            private static final long serialVersionUID = 1L;
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean isS, boolean hasF, int r, int c) {
                Component comp = super.getTableCellRendererComponent(t,v,isS,hasF,r,c);
                String estado = (String)t.getValueAt(r, 2);
                if(estado.equals("AGOTADO")) { comp.setBackground(Color.RED); comp.setForeground(Color.WHITE); }
                else if(estado.equals("BAJO")) { comp.setBackground(Color.YELLOW); comp.setForeground(Color.BLACK); }
                else { comp.setBackground(Color.WHITE); comp.setForeground(Color.BLACK); }
                return comp;
            }
        });
        
        for(Producto p: new ProductoController().obtenerTodos()) {
            String est = (p.getStockActual() == 0) ? "AGOTADO" : (p.getStockActual() <= p.getStockMinimo()) ? "BAJO" : "OK";
            mod.addRow(new Object[]{p.getNombre(), p.getStockActual(), est});
        }
    }
}
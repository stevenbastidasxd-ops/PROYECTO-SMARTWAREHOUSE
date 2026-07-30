package smartwarehouse.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import smartwarehouse.threads.HistorialAsyncThread;

public class HistorialView extends JFrame {
    private static final long serialVersionUID = 1L;
    
    
    private DefaultTableModel mod = new DefaultTableModel(new Object[]{"ID", "Producto", "Tipo", "Cantidad", "Fecha", "Usuario"}, 0);

    public HistorialView() {
        setTitle("Historial de Movimientos (Auditoría Asíncrona) - Bastipan");
        setSize(850, 520); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setIconImage(new ImageIcon("bastipan.png").getImage());

        Font fNormal = new Font("Segoe UI", Font.PLAIN, 14);
        Font fBold = new Font("Segoe UI", Font.BOLD, 14);

        JTable tab = new JTable(mod);
        tab.setFont(fNormal);
        tab.setRowHeight(25);
        tab.getTableHeader().setFont(fBold);
        tab.getTableHeader().setBackground(new Color(230, 235, 240));

        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBorder(new EmptyBorder(15, 15, 15, 15));
        panelTabla.add(new JScrollPane(tab), BorderLayout.CENTER);
        add(panelTabla, BorderLayout.CENTER);

        // Disparamos el Hilo Asíncrono 
        new HistorialAsyncThread(mod).start();
    }
}
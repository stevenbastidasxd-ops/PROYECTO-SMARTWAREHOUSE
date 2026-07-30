package smartwarehouse.view;

import javax.swing.*; 
import javax.swing.border.EmptyBorder;
import java.awt.*;
import smartwarehouse.controller.MovimientoController; 
import smartwarehouse.model.*;

public class SalidaView extends JFrame {
    private static final long serialVersionUID = 1L;
    private MovimientoController ctrl = new MovimientoController();
    
    public SalidaView(Usuario u) {
        setTitle("Despacho de Insumos"); setSize(450, 320); 
        setLocationRelativeTo(null); setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setIconImage(new ImageIcon("bastipan.png").getImage());
        
        JPanel p = new JPanel(new GridLayout(5, 2, 10, 15)); 
        p.setBorder(new EmptyBorder(20, 25, 20, 25));
        Font f = new Font("Segoe UI", Font.BOLD, 14);
        
        JComboBox<Producto> cbProd = new JComboBox<>(); 
        for(Producto pr: ctrl.listarProductos()) cbProd.addItem(pr);
        
        JTextField tId = new JTextField(); tId.setFont(f);
        JTextField tMotivo = new JTextField("Venta"); tMotivo.setFont(f);
        JSpinner sC = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1)); sC.setFont(f);
        
        p.add(new JLabel("ID Transacción:")).setFont(f); p.add(tId); 
        p.add(new JLabel("Producto:")).setFont(f); p.add(cbProd);
        p.add(new JLabel("Cantidad:")).setFont(f); p.add(sC); 
        p.add(new JLabel("Motivo:")).setFont(f); p.add(tMotivo);
        
        JButton btn = new JButton("DESPACHAR"); 
        btn.setFont(f); btn.setBackground(new Color(0, 123, 255)); btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false); btn.setOpaque(true); btn.setContentAreaFilled(true);
        
        p.add(new JLabel("")); p.add(btn); add(p);
        
        btn.addActionListener(e -> {
            try {
                ctrl.registrarSalida(Integer.parseInt(tId.getText().isEmpty() ? "0" : tId.getText()), (Producto)cbProd.getSelectedItem(), (int)sC.getValue(), tMotivo.getText(), u);
                JOptionPane.showMessageDialog(this, "¡Stock Descontado Exitosamente!"); dispose();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Alerta", JOptionPane.ERROR_MESSAGE); }
        });
    }
}
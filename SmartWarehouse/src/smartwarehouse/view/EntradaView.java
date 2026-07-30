package smartwarehouse.view;

import javax.swing.*; 
import javax.swing.border.EmptyBorder;
import java.awt.*;
import smartwarehouse.controller.EntradaController; 
import smartwarehouse.model.*;

public class EntradaView extends JFrame {
    private static final long serialVersionUID = 1L;
    private EntradaController ctrl = new EntradaController();
    
    public EntradaView() {
        setTitle("Recepción de Mercadería"); setSize(450, 320); 
        setLocationRelativeTo(null); setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setIconImage(new ImageIcon("bastipan.png").getImage());
        
        JPanel p = new JPanel(new GridLayout(5, 2, 10, 15)); 
        p.setBorder(new EmptyBorder(20, 25, 20, 25));
        Font f = new Font("Segoe UI", Font.BOLD, 14);
        
        JComboBox<Producto> cbProd = new JComboBox<>(); 
        for(Producto pr: ctrl.listarProductos()) cbProd.addItem(pr);
        
        JComboBox<Proveedor> cbProv = new JComboBox<>(); 
        for(Proveedor pv: ctrl.listarProveedores()) cbProv.addItem(pv);
        
        JTextField tId = new JTextField(); tId.setFont(f);
        JSpinner sC = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1)); sC.setFont(f);
        
        p.add(new JLabel("ID Movimiento:")).setFont(f); p.add(tId); 
        p.add(new JLabel("Producto:")).setFont(f); p.add(cbProd);
        p.add(new JLabel("Proveedor:")).setFont(f); p.add(cbProv);
        p.add(new JLabel("Cantidad a Ingresar:")).setFont(f); p.add(sC); 
        
        JButton btn = new JButton("REGISTRAR INGRESO"); 
        btn.setFont(f); btn.setBackground(new Color(40, 167, 69)); btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false); btn.setOpaque(true); btn.setContentAreaFilled(true);
        
        p.add(new JLabel("")); p.add(btn); 
        add(p);
        
        btn.addActionListener(e -> {
            try {
                ctrl.registrarEntrada(Integer.parseInt(tId.getText().isEmpty() ? "0" : tId.getText()), (Producto)cbProd.getSelectedItem(), (Proveedor)cbProv.getSelectedItem(), (int)sC.getValue(), "OK");
                JOptionPane.showMessageDialog(this, "¡Ingreso Registrado con Éxito!"); dispose();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        });
    }
}
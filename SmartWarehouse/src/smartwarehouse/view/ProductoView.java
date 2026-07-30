package smartwarehouse.view;

import javax.swing.*; 
import javax.swing.table.DefaultTableModel; 
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import smartwarehouse.controller.ProductoController; 
import smartwarehouse.model.*;

public class ProductoView extends JFrame {
    private static final long serialVersionUID = 1L;
    private ProductoController ctrl = new ProductoController();
    private DefaultTableModel mod = new DefaultTableModel(new Object[]{"ID", "Nombre/Insumo", "Cat", "Precio ($)", "Stock", "Mínimo", "ID Prov"}, 0);
    
    public ProductoView(Usuario u) {
        setTitle("Gestión de Insumos - Bastipan"); 
        setSize(850, 520); // Tamaño optimizado
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setIconImage(new ImageIcon("bastipan.png").getImage());
        
        Font fuenteNormal = new Font("Segoe UI", Font.PLAIN, 14);
        Font fuenteNegrita = new Font("Segoe UI", Font.BOLD, 14);

        JTable tab = new JTable(mod); 
        tab.setFont(fuenteNormal); tab.setRowHeight(25); 
        tab.getTableHeader().setFont(fuenteNegrita);
        tab.getTableHeader().setBackground(new Color(230, 235, 240));
        
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBorder(new EmptyBorder(10, 15, 5, 15));
        panelTabla.add(new JScrollPane(tab), BorderLayout.CENTER);
        add(panelTabla, BorderLayout.CENTER);
        
        JPanel pForm = new JPanel(new GridLayout(2, 8, 5, 10)); 
        pForm.setBorder(BorderFactory.createTitledBorder(
            new EmptyBorder(5, 15, 10, 15), 
            "Formulario de Registro", TitledBorder.LEFT, TitledBorder.TOP, fuenteNegrita, Color.DARK_GRAY));
        
        JTextField tI = new JTextField(); tI.setFont(fuenteNormal);
        JTextField tN = new JTextField(); tN.setFont(fuenteNormal);
        JTextField tC = new JTextField(); tC.setFont(fuenteNormal);
        JTextField tP = new JTextField(); tP.setFont(fuenteNormal);
        JTextField tS = new JTextField(); tS.setFont(fuenteNormal);
        JTextField tM = new JTextField(); tM.setFont(fuenteNormal);
        JTextField tPr = new JTextField(); tPr.setFont(fuenteNormal);
        
        pForm.add(crearEtiqueta("ID:", fuenteNegrita)); pForm.add(tI); 
        pForm.add(crearEtiqueta("Nombre:", fuenteNegrita)); pForm.add(tN); 
        pForm.add(crearEtiqueta("ID Cat:", fuenteNegrita)); pForm.add(tC);
        pForm.add(crearEtiqueta("Precio:", fuenteNegrita)); pForm.add(tP); 
        
        pForm.add(crearEtiqueta("Stock:", fuenteNegrita)); pForm.add(tS); 
        pForm.add(crearEtiqueta("Mínimo:", fuenteNegrita)); pForm.add(tM); 
        pForm.add(crearEtiqueta("ID Prov:", fuenteNegrita)); pForm.add(tPr);
        
        JButton bG = new JButton("GUARDAR"); 
        bG.setFont(fuenteNegrita); bG.setBackground(new Color(40, 167, 69)); bG.setForeground(Color.WHITE); 
        bG.setFocusPainted(false); bG.setOpaque(true); bG.setContentAreaFilled(true);
        
        JButton bE = new JButton("ELIMINAR");
        bE.setFont(fuenteNegrita); bE.setBackground(new Color(220, 53, 69)); bE.setForeground(Color.WHITE); 
        bE.setFocusPainted(false); bE.setOpaque(true); bE.setContentAreaFilled(true);
        
        // CORRECCIÓN CLAVE: El bodeguero SÍ puede guardar, solo le bloqueamos el botón eliminar
        if(u.getRol().equals("BODEGUERO")){ bE.setEnabled(false); }
        
        pForm.add(bG); pForm.add(bE); 
        add(pForm, BorderLayout.SOUTH);
        
        bG.addActionListener(e -> {
            try {
                // Validación de Regex
                if(!tN.getText().matches("^[A-Za-záéíóúÁÉÍÓÚ0-9 ]{3,60}$")) { 
                    JOptionPane.showMessageDialog(this, "Nombre inválido. Use entre 3 y 60 caracteres.", "Error", JOptionPane.ERROR_MESSAGE); return; 
                }
                
                int id = Integer.parseInt(tI.getText().isEmpty() ? "0" : tI.getText());
                double precio = Double.parseDouble(tP.getText());
                int stock = Integer.parseInt(tS.getText());
                int min = Integer.parseInt(tM.getText());
                int prov = Integer.parseInt(tPr.getText());
                
                boolean exito = ctrl.registrar(id, tN.getText(), tC.getText(), precio, stock, min, prov);
                
                if (exito) {
                    JOptionPane.showMessageDialog(this, "¡Producto guardado exitosamente!");
                    cargar(); 
                    // Limpia las casillas para un nuevo registro
                    tI.setText(""); tN.setText(""); tC.setText(""); tP.setText(""); tS.setText(""); tM.setText(""); tPr.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Error al guardar en la Base de Datos.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Asegúrese de ingresar números válidos en Precio, Stock, Mínimo y Proveedor.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        bE.addActionListener(e -> { 
            int fila = tab.getSelectedRow();
            if(fila >= 0) { ctrl.eliminar((int)tab.getValueAt(fila, 0)); cargar(); }
            else { JOptionPane.showMessageDialog(this, "Seleccione un producto de la tabla para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE); }
        });
        cargar();
    }
    
    private void cargar() { 
        mod.setRowCount(0); 
        for(Producto p: ctrl.obtenerTodos()) {
            mod.addRow(new Object[]{p.getId(), p.getNombre(), p.getCategoria(), p.getPrecio(), p.getStockActual(), p.getStockMinimo(), p.getProveedorId()}); 
        }
    }
    private JLabel crearEtiqueta(String t, Font f) { JLabel l = new JLabel(t); l.setFont(f); return l; }
}
package smartwarehouse.view;

import javax.swing.*; 
import javax.swing.table.DefaultTableModel; 
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import smartwarehouse.controller.ProveedorController; 
import smartwarehouse.model.Proveedor;

public class ProveedorView extends JFrame {
    private static final long serialVersionUID = 1L;
    private ProveedorController ctrl = new ProveedorController();
    private DefaultTableModel mod = new DefaultTableModel(new Object[]{"ID", "Empresa", "RUC", "Teléfono", "Correo", "Dirección"}, 0);
    
    public ProveedorView() {
        setTitle("Gestión de Proveedores - Bastipan"); 
        setSize(850, 480); 
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setIconImage(new ImageIcon("bastipan.png").getImage());
        
        Font fNormal = new Font("Segoe UI", Font.PLAIN, 14);
        Font fBold = new Font("Segoe UI", Font.BOLD, 14);

        JTable tab = new JTable(mod); 
        tab.setFont(fNormal); tab.setRowHeight(25);
        tab.getTableHeader().setFont(fBold);
        tab.getTableHeader().setBackground(new Color(230, 235, 240));
        
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBorder(new EmptyBorder(10, 15, 5, 15));
        panelTabla.add(new JScrollPane(tab), BorderLayout.CENTER);
        add(panelTabla, BorderLayout.CENTER);
        
        JPanel pForm = new JPanel(new GridLayout(2, 6, 10, 10)); 
        pForm.setBorder(BorderFactory.createTitledBorder(
            new EmptyBorder(5, 15, 15, 15), 
            "Datos del Proveedor", TitledBorder.LEFT, TitledBorder.TOP, fBold, Color.DARK_GRAY));
        
        JTextField tI = new JTextField(); tI.setFont(fNormal);
        JTextField tN = new JTextField(); tN.setFont(fNormal);
        JTextField tR = new JTextField(); tR.setFont(fNormal);
        JTextField tT = new JTextField(); tT.setFont(fNormal);
        JTextField tE = new JTextField(); tE.setFont(fNormal);
        JTextField tD = new JTextField(); tD.setFont(fNormal);
        
        pForm.add(crearEtiqueta("ID:", fBold)); pForm.add(tI); 
        pForm.add(crearEtiqueta("Empresa:", fBold)); pForm.add(tN); 
        pForm.add(crearEtiqueta("RUC:", fBold)); pForm.add(tR);
        pForm.add(crearEtiqueta("Tel:", fBold)); pForm.add(tT); 
        pForm.add(crearEtiqueta("Mail:", fBold)); pForm.add(tE); 
        pForm.add(crearEtiqueta("Dir:", fBold)); pForm.add(tD);
        
        JButton bG = new JButton("GUARDAR"); 
        bG.setFont(fBold); bG.setBackground(new Color(0, 123, 255)); bG.setForeground(Color.WHITE); 
        bG.setFocusPainted(false); bG.setOpaque(true); bG.setContentAreaFilled(true);
        
        // Panel contenedor para centrar el botón debajo del grid
        JPanel panelBoton = new JPanel();
        panelBoton.add(bG);
        
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.add(pForm, BorderLayout.CENTER);
        panelInferior.add(panelBoton, BorderLayout.SOUTH);
        add(panelInferior, BorderLayout.SOUTH);
        
        bG.addActionListener(e -> {
            if(!tR.getText().matches("^[0-9]{13}$")) { 
                JOptionPane.showMessageDialog(this, "El RUC debe tener 13 números.", "Aviso", JOptionPane.WARNING_MESSAGE); return; 
            }
            ctrl.guardar(Integer.parseInt(tI.getText().isEmpty() ? "0" : tI.getText()), tN.getText(), tR.getText(), tT.getText(), tE.getText(), tD.getText()); 
            cargar();
        }); 
        cargar();
    }
    
    private void cargar() { 
        mod.setRowCount(0); 
        for(Proveedor p: ctrl.listar()) { mod.addRow(new Object[]{p.getId(), p.getNombre(), p.getRuc(), p.getTelefono(), p.getEmail(), p.getDireccion()}); }
    }
    private JLabel crearEtiqueta(String t, Font f) { JLabel l = new JLabel(t); l.setFont(f); return l; }
}
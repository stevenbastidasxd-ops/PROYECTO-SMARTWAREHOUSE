package smartwarehouse.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import smartwarehouse.model.Usuario;
import smartwarehouse.threads.StockMonitorThread;
import smartwarehouse.whatsapp.WhatsAppService;
import java.awt.*;

public class MenuView extends JFrame {
    private static final long serialVersionUID = 1L;

    public MenuView(Usuario u) {
        // Ahora muestra el Nombre Completo (Ej. "Logueado como: Steveen Bastidas (ADMINISTRADOR)")
        setTitle("Bastipan ERP - Logueado como: " + u.getNombreCompleto() + " (" + u.getRol() + ")"); 
        setSize(450, 650); 
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false); 
        setIconImage(new ImageIcon("bastipan.png").getImage());
        
        JPanel panelPrincipal = new JPanel(new GridLayout(0, 1, 10, 15));
        panelPrincipal.setBorder(new EmptyBorder(20, 25, 20, 25)); 
        panelPrincipal.setBackground(new Color(240, 245, 250)); 
        
        Font fBtn = new Font("Segoe UI", Font.BOLD, 14);

        JButton btnProd = crearBoton("1. GESTIÓN DE INSUMOS", fBtn);
        JButton btnProv = crearBoton("2. GESTIÓN DE PROVEEDORES", fBtn);
        JButton btnEnt = crearBoton("3. REGISTRAR INGRESO", fBtn);
        JButton btnSal = crearBoton("4. REGISTRAR DESPACHO", fBtn);
        JButton btnHist = crearBoton("5. HISTORIAL DE MOVIMIENTOS", fBtn);
        JButton btnAlert = crearBoton("6. ALERTAS DE STOCK", fBtn);
        JButton btnRep = crearBoton("7. REPORTE GENERAL", fBtn);

        // --- BOTÓN SOS (Etiquetado con nombre real) ---
        JButton btnSOS = new JButton("🚨 EMERGENCIA (S.O.S)");
        btnSOS.setFont(new Font("Segoe UI", Font.BOLD, 15)); 
        btnSOS.setBackground(new Color(220, 53, 69)); 
        btnSOS.setForeground(Color.WHITE); 
        btnSOS.setFocusPainted(false);
        btnSOS.setOpaque(true); 
        btnSOS.setContentAreaFilled(true);
        btnSOS.addActionListener(e -> WhatsAppService.enviarMensaje("ALERTA BASTIPAN\nEl usuario *" + u.getNombreCompleto() + "* solicita ayuda urgente en mostrador."));
        
        // --- BOTÓN CERRAR SESIÓN ---
        JButton btnSalir = new JButton("🚪 CERRAR SESIÓN");
        btnSalir.setFont(new Font("Segoe UI", Font.BOLD, 15)); 
        btnSalir.setBackground(new Color(108, 117, 125)); 
        btnSalir.setForeground(Color.WHITE); 
        btnSalir.setFocusPainted(false);
        btnSalir.setOpaque(true); 
        btnSalir.setContentAreaFilled(true);
        btnSalir.addActionListener(e -> { dispose(); new LoginView().setVisible(true); });

        // --- ROLES ---
        if(u.getRol().equals("BODEGUERO")) { 
            btnSal.setEnabled(false); btnHist.setEnabled(false); btnRep.setEnabled(false); 
        } else if (u.getRol().equals("VENDEDOR")) {
            btnProd.setEnabled(false); btnProv.setEnabled(false); btnEnt.setEnabled(false); 
            btnHist.setEnabled(false); btnAlert.setEnabled(false); btnRep.setEnabled(false);
        } else if (u.getRol().equals("ADMINISTRADOR")) {
            new StockMonitorThread().start(); 
            btnSOS.setVisible(false); 
        }

        // --- ACCIONES ---
        btnProd.addActionListener(e -> new ProductoView(u).setVisible(true));
        btnProv.addActionListener(e -> new ProveedorView().setVisible(true));
        btnEnt.addActionListener(e -> new EntradaView().setVisible(true));
        btnSal.addActionListener(e -> new SalidaView(u).setVisible(true));
        btnHist.addActionListener(e -> new HistorialView().setVisible(true));
        btnAlert.addActionListener(e -> new AlertaView().setVisible(true));
        btnRep.addActionListener(e -> new ReporteView().setVisible(true));

        panelPrincipal.add(btnProd); panelPrincipal.add(btnProv); panelPrincipal.add(btnEnt); 
        panelPrincipal.add(btnSal); panelPrincipal.add(btnHist); panelPrincipal.add(btnAlert); panelPrincipal.add(btnRep); 
        
        if (!u.getRol().equals("ADMINISTRADOR")) panelPrincipal.add(btnSOS);
        panelPrincipal.add(btnSalir); add(panelPrincipal);
    }

    private JButton crearBoton(String texto, Font fuente) {
        JButton btn = new JButton(texto); btn.setFont(fuente); btn.setBackground(Color.WHITE); btn.setFocusPainted(false); 
        btn.setOpaque(true); btn.setContentAreaFilled(true); 
        return btn;
    }
}
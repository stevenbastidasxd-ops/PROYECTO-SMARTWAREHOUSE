package smartwarehouse.view;

import javax.swing.*;
import javax.swing.border.LineBorder;
import smartwarehouse.controller.AuthController;
import smartwarehouse.model.Usuario;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class LoginView extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$";

    public LoginView() {
        setTitle("Bastipan ERP - Inicio de Sesión"); 
        // 1. Aumentamos el tamaño de la ventana para que nada se corte
        setSize(400, 520); 
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setIconImage(new ImageIcon("bastipan.png").getImage());
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(20, 20, 20)); 

        // --- SECCIÓN DEL LOGO ---
        ImageIcon iconOriginal = new ImageIcon("bastipan.png");
        Image imagenEscalada = iconOriginal.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(imagenEscalada));
        lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
        lblLogo.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0)); 
        add(lblLogo, BorderLayout.NORTH); 
        
        // --- SECCIÓN DEL FORMULARIO (Mejorado con BoxLayout) ---
        JPanel pForm = new JPanel(); 
        pForm.setLayout(new BoxLayout(pForm, BoxLayout.Y_AXIS));
        pForm.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));
        pForm.setOpaque(false); 
        
        JLabel lblUser = new JLabel("Usuario:"); 
        lblUser.setForeground(Color.WHITE);
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUser.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JTextField txtU = new JTextField(); 
        txtU.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Fija la altura a 30px
        txtU.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblPass = new JLabel("Clave:"); 
        lblPass.setForeground(Color.WHITE);
        lblPass.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblPass.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPasswordField txtP = new JPasswordField(); 
        txtP.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30)); // Fija la altura a 30px
        txtP.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Añadimos los elementos con espacios (RigidArea) entre ellos para que respiren
        pForm.add(lblUser); 
        pForm.add(Box.createRigidArea(new Dimension(0, 5)));
        pForm.add(txtU); 
        pForm.add(Box.createRigidArea(new Dimension(0, 15)));
        pForm.add(lblPass); 
        pForm.add(Box.createRigidArea(new Dimension(0, 5)));
        pForm.add(txtP); 
        add(pForm, BorderLayout.CENTER);
        
        // --- SECCIÓN DE BOTÓN Y ERRORES ---
        JPanel pBtn = new JPanel(); 
        pBtn.setOpaque(false);
        pBtn.setLayout(new BoxLayout(pBtn, BoxLayout.Y_AXIS));
        pBtn.setBorder(BorderFactory.createEmptyBorder(0, 40, 30, 40));
        
        JLabel lblError = new JLabel("Mínimo 8 chars, 1 mayúscula, 1 número, 1 especial"); 
        lblError.setForeground(Color.GRAY);
        lblError.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblError.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton btn = new JButton("INGRESAR");
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btn.setBackground(new Color(240, 173, 78)); 
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        pBtn.add(lblError); 
        pBtn.add(Box.createRigidArea(new Dimension(0, 10))); 
        pBtn.add(btn);
        add(pBtn, BorderLayout.SOUTH);
        
        // --- EVENTO: VALIDACIÓN EN TIEMPO REAL ---
        txtP.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String password = new String(txtP.getPassword());
                if (password.isEmpty() || password.matches(PASSWORD_REGEX)) {
                    txtP.setBorder(UIManager.getLookAndFeel().getDefaults().getBorder("TextField.border"));
                    lblError.setForeground(Color.GRAY);
                    lblError.setText("Mínimo 8 chars, 1 mayúscula, 1 número, 1 especial");
                } else {
                    txtP.setBorder(new LineBorder(Color.RED, 2));
                    lblError.setForeground(Color.RED);
                    lblError.setText("La contraseña no cumple los requisitos");
                }
            }
        });

        // --- ACCIÓN DE LOGIN ---
        btn.addActionListener(e -> {
            String password = new String(txtP.getPassword());
            if (!password.matches(PASSWORD_REGEX)) {
                 JOptionPane.showMessageDialog(this, "Formato incorrecto.", "Validación", JOptionPane.WARNING_MESSAGE);
                 return;
            }
            Usuario u = new AuthController().autenticar(txtU.getText(), password);
            if(u != null) { 
                dispose(); 
                new MenuView(u).setVisible(true); 
            } else { 
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas.", "Error", JOptionPane.ERROR_MESSAGE); 
            }
        });
    }
}
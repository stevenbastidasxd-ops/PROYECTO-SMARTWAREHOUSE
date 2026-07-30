package smartwarehouse.main;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import smartwarehouse.view.LoginView;

public class Main {
    public static void main(String[] args) {
        
        // --- INICIO DE CONFIGURACIÓN VISUAL ---
        // Esto le dice a Java que apague el "Metal" (azul) y use el diseño de tu PC
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("No se pudo cargar el diseño visual del sistema.");
        }
        // --- FIN DE CONFIGURACIÓN VISUAL ---

        SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}
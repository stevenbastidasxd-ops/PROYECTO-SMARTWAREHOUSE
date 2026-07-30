package smartwarehouse.whatsapp;

import java.awt.Desktop;
import java.net.URI;

public class WhatsAppService {
    public static void enviarMensaje(String mensaje) {
        try {
            String telefono = "593990820063"; // Cambia al número real
            String textoFormateado = mensaje.replace("\n", "%0A").replace(" ", "%20");
            String url = "https://api.whatsapp.com/send?phone=" + telefono + "&text=" + textoFormateado;

            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(url));
            }
        } catch (Exception e) { System.err.println("Error WhatsApp: " + e.getMessage()); }
    }
}
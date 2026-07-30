package smartwarehouse.util;

import java.util.regex.Pattern;

public class ValidadorSeguridad {
    private static final String RUC_REGEX = "^[0-9]{13}$";
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final String TELEFONO_REGEX = "^[0-9]{9,10}$";

    public static boolean validarRUC(String ruc) {
        return ruc != null && Pattern.matches(RUC_REGEX, ruc);
    }

    public static boolean validarEmail(String email) {
        return email != null && Pattern.matches(EMAIL_REGEX, email);
    }

    public static boolean validarTelefono(String telefono) {
        return telefono != null && Pattern.matches(TELEFONO_REGEX, telefono);
    }
}
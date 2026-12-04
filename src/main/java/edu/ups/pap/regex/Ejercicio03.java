package edu.ups.pap.regex;

import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/** E03: Correos institucionales. Contrato completo en README.md. */
public class Ejercicio03 {
    private static final Pattern FORMATO = Pattern.compile(
        "(?i)(?!.*\\.\\.)[A-Za-z0-9](?:[A-Za-z0-9._-]*[A-Za-z0-9])?@(ups\\.edu\\.ec|est\\.ups\\.edu\\.ec)");
        
    public static boolean validar(String texto) {
        return texto != null && FORMATO.matcher(texto).matches();
    }
}
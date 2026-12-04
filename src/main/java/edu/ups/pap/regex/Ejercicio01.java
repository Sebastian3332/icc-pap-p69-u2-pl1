package edu.ups.pap.regex;

import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/** E01: Palabras del catálogo. Contrato completo en README.md. */
public class Ejercicio01 {

    private static final Pattern FORMATO = Pattern.compile("[a-z]{4,12}");

    public static boolean validar(String texto) {
      return texto != null && FORMATO.matcher(texto).matches();
    }
    
}



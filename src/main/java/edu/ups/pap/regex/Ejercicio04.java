package edu.ups.pap.regex;

import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/** E04: Tramas de sensores. Contrato completo en README.md. */
public class Ejercicio04 {
    private static final Pattern FORMATO = Pattern.compile("([THP])(?!000)[0-9]{3};(-?(0|[1-9][0-9]{0,3})(,[0-9]{1,2})?);(C|PCT|HPA)");
    public static boolean validar(String texto) {
        if (texto == null) {
            return false;
        }

        Matcher matcher = FORMATO.matcher(texto);

        if(!matcher.matches()) {
            return false;
        }

        String codigo = matcher.group(1);
        String unidad = matcher.group(5);

        if(codigo.equals("T") && unidad.equals("C")) {
            return true;
        }

        if(codigo.equals("H") && unidad.equals("PCT")) {
            return true;
        }

        if(codigo.equals("P") && unidad.equals("HPA")) {
            return true;
        }
        return false;
    }
}

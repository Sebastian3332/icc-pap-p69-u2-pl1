package edu.ups.pap.regex;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/** E06: Palabras dentro de un texto. Contrato completo en README.md. */
public class Ejercicio06 {
   
    public static List<String> buscar(String texto, String palabra) {

        List<String> resultados = new ArrayList<>();

        if(texto == null || palabra == null || !palabra.matches("[A-Za-z]+")) {
            return resultados;
        }
        
        Pattern FORMATO = Pattern.compile("(?i)(?<![A-Za-z0-9_])" + Pattern.quote(palabra) + "(?![A-Za-z0-9_])");

        Matcher matcher = FORMATO.matcher(texto);

        while(matcher.find()) {
            resultados.add(matcher.group());
        }

        return resultados;
    }
}

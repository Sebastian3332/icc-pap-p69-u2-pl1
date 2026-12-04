package edu.ups.pap.regex;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/** E07: Extracción de tramas. Contrato completo en README.md. */
public class Ejercicio07 {
    private static final Pattern FORMATO = Pattern.compile("([THP])(?!000)[0-9]{3};(-?(0|[1-9][0-9]{0,3})(,[0-9]{1,2})?);(C|PCT|HPA)");
    public static List<String> extraer(String texto) {

        List<String> resultados = new ArrayList<>();

        if (texto == null) {
            return resultados;
        }
        //                 Tabulación, Retorno de carro, Espacio, Corchetes, Paréntesis, Llaves
        String[] partes = texto.split("[\\x09-\\x0D\\x20\\[\\]\\(\\)\\{\\}]+");

        for (String parte : partes) {

            Matcher matcher = FORMATO.matcher(parte);

            if (matcher.matches()) {

                String codigo = matcher.group(1);
                String unidad = matcher.group(5);

                if (codigo.equals("T") && unidad.equals("C")) {
                    resultados.add(parte);
                }

                if (codigo.equals("H") && unidad.equals("PCT")) {
                    resultados.add(parte);
                }

                if (codigo.equals("P") && unidad.equals("HPA")) {
                    resultados.add(parte);
                }
            }
        }

        return resultados;
    }
        
    
}

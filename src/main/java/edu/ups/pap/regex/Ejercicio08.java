package edu.ups.pap.regex;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/** E08: Análisis de registros. Contrato completo en README.md. */
public class Ejercicio08 {
    
    private static final Pattern IP = Pattern.compile(
        "((25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9][0-9]?|0)\\.){3}(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9][0-9]?|0)"
    );

    private static final Pattern TRAMA = Pattern.compile(
        "([THP](?!000)[0-9]{3});(-?(0|[1-9][0-9]{0,3})(,[0-9]{1,2})?);(C|PCT|HPA)"
    );

    public static List<String> analizar(String texto) {
        List<String> resultados = new ArrayList<>();

        if (texto == null || texto.isEmpty()) {
            return resultados;
        }

        String[] lineas = texto.split("\\r?\\n", -1);

        for (String linea : lineas) {

            String[] campos = linea.split(" ", -1);

            if (campos.length != 3) {
                continue;
            }

            String nivel = campos[0];
            String ip = campos[1];
            String trama = campos[2];

            if (!nivel.matches("INFO|WARN|ERROR")) {
                continue;
            }

            if (!IP.matcher(ip).matches()) {
                continue;
            }

            Matcher matcher = TRAMA.matcher(trama);

            if (!matcher.matches()) {
                continue;
            }

            String codigo = matcher.group(1);
            String valor = matcher.group(2);
            String unidad = matcher.group(5);

            if (codigo.startsWith("T") && unidad.equals("C")) {
                resultados.add(nivel + "|" + ip + "|" + codigo + "|" + valor + "|" + unidad);
            }

            if (codigo.startsWith("H") && unidad.equals("PCT")) {
                resultados.add(nivel + "|" + ip + "|" + codigo + "|" + valor + "|" + unidad);
            }

            if (codigo.startsWith("P") && unidad.equals("HPA")) {
                resultados.add(nivel + "|" + ip + "|" + codigo + "|" + valor + "|" + unidad);
            }
        }

        return resultados;
    }
}

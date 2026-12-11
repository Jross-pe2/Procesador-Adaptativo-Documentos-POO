package pe.utp;

import java.nio.charset.StandardCharsets;
import java.util.*;

/** Entrada inmutable. Los umbrales usan octetos UTF-8, sin redondear. */
public record Documento(String nombre, String texto) {
    public Documento {
        if (nombre == null || nombre.isBlank() || texto == null || texto.isBlank())
            throw new IllegalArgumentException("Indique nombre y texto no vacío");
    }
    public int bytes() { return texto.getBytes(StandardCharsets.UTF_8).length; }
    public int caracteres() { return texto.codePointCount(0, texto.length()); }
    public List<String> palabras() {
        return Arrays.asList(texto.strip().split("(?U)\\s+"));
    }
}

package pe.utp;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.Strictness;
import java.util.*;
import java.io.*;
import java.nio.file.*;

/** Configuración de la aplicación al iniciar. */
public record Configuracion(int limiteBytes, long limiteMs, String url, List<String> plugins) {
    public Configuracion {
        if (limiteBytes < 2 || limiteBytes > 10000000 || limiteMs < 1 || limiteMs > 60000
            || url == null || !url.matches("jdbc:h2:file:[a-zA-Z0-9_./-]+"))
            throw new IllegalArgumentException("Revise los umbrales o la ruta H2");
        plugins = List.copyOf(plugins);
    }
    public static Configuracion leer(Path p) throws IOException {
        String texto = Files.readString(p);
        Gson gson = new GsonBuilder().setStrictness(Strictness.STRICT).create();
        try {
            Configuracion configuracion = gson.fromJson(texto, Configuracion.class);
            if (configuracion == null) {
                throw new IOException("Configuración vacía en " + p);
            }
            return configuracion;
        } catch (JsonParseException e) {
            throw new IOException("JSON inválido en " + p + ". Revise la sintaxis y los tipos de los campos.", e);
        }
    }
}

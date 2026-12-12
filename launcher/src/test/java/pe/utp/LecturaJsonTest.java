package pe.utp;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class LecturaJsonTest {
    @TempDir Path directorio;

    @Test void informaArchivoConSintaxisInvalida() throws IOException {
        Path archivo = directorio.resolve("config.json");
        Files.writeString(archivo, "{");
        IOException error = assertThrows(IOException.class, () -> Configuracion.leer(archivo));
        assertTrue(error.getMessage().contains("JSON inválido"));
        assertTrue(error.getMessage().contains(archivo.toString()));
        assertNotNull(error.getCause());
    }

    @Test void informaConfiguracionVacia() throws IOException {
        Path archivo = directorio.resolve("vacio.json");
        Files.writeString(archivo, "  ");
        IOException error = assertThrows(IOException.class, () -> Configuracion.leer(archivo));
        assertTrue(error.getMessage().contains("Configuración vacía"));
    }
}

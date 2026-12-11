package pe.utp;

import java.util.List;
import java.util.Scanner;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PluginsObligatoriosTest {
    private String mensajeAlIniciar(List<String> clases) {
        var cfg = new Configuracion(100, 500, "jdbc:h2:file:./data/prueba", clases);
        try (var entrada = new Scanner("")) {
            return assertThrows(IllegalArgumentException.class,
                () -> new Main(entrada, cfg, null)).getMessage();
        }
    }

    @Test void identificaSoloElPluginScalaAusente() {
        assertEquals("Faltan procesadores en config.json: Precise",
            mensajeAlIniciar(List.of("pe.utp.FastProcessor", "pe.utp.SafeProcessor")));
    }

    @Test void enumeraVariosAusentesEnOrdenEstable() {
        assertEquals("Faltan procesadores en config.json: Fast, Safe",
            mensajeAlIniciar(List.of("pe.utp.PreciseProcessor")));
    }
}

package dev.rzclient;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

final class Config {
    private static Path ruta() {
        return FabricLoader.getInstance().getConfigDir().resolve("rzclient.properties");
    }

    static void cargar() {
        Modulo.SPRINT.activo = false;
        Properties p = new Properties();
        try (Reader r = Files.newBufferedReader(ruta())) {
            p.load(r);
        } catch (IOException e) {
            return;
        }
        for (Modulo m : Modulo.values()) {
            m.activo = Boolean.parseBoolean(p.getProperty(m.name(), String.valueOf(m.activo)));
        }
    }

    static void guardar() {
        Properties p = new Properties();
        for (Modulo m : Modulo.values()) p.setProperty(m.name(), String.valueOf(m.activo));
        try (Writer w = Files.newBufferedWriter(ruta())) {
            p.store(w, "RzClient");
        } catch (IOException e) {
            System.err.println("No se pudo guardar la configuracion: " + e.getMessage());
        }
    }
}

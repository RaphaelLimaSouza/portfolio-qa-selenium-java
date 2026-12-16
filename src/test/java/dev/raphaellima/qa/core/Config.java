package dev.raphaellima.qa.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Lê config.properties, permitindo sobrescrever qualquer chave com -Dchave=valor. */
public final class Config {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = Config.class.getResourceAsStream("/config.properties")) {
            PROPS.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível ler config.properties", e);
        }
    }

    private Config() {}

    public static String get(String chave) {
        return System.getProperty(chave, PROPS.getProperty(chave));
    }

    public static String baseUrl() { return get("base.url"); }
    public static String apiUrl() { return get("api.url"); }
    public static String browser() { return get("browser"); }
    public static boolean headless() { return Boolean.parseBoolean(get("headless")); }
    public static int timeout() { return Integer.parseInt(get("timeout.segundos")); }
}

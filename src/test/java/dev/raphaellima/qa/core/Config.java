package dev.raphaellima.qa.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

/**
 * Configuração dos testes, lida nesta ordem de prioridade:
 *
 * <ol>
 *   <li>propriedade de sistema: {@code mvn test -Dbrowser=firefox}</li>
 *   <li>variável de ambiente: {@code BROWSER=firefox} (chave em maiúsculas, ponto vira {@code _})</li>
 *   <li>valor padrão em {@code config.properties}</li>
 * </ol>
 *
 * Assim o mesmo código roda na máquina local, no Docker e em qualquer pipeline sem alteração.
 */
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
        String sistema = System.getProperty(chave);
        if (sistema != null && !sistema.isBlank()) {
            return sistema;
        }
        String ambiente = System.getenv(chave.toUpperCase(Locale.ROOT).replace('.', '_'));
        if (ambiente != null && !ambiente.isBlank()) {
            return ambiente;
        }
        return PROPS.getProperty(chave);
    }

    public static String baseUrl() { return get("base.url"); }
    public static String apiUrl() { return get("api.url"); }
    public static String browser() { return get("browser"); }
    public static boolean headless() { return Boolean.parseBoolean(get("headless")); }
    public static int timeout() { return Integer.parseInt(get("timeout.segundos")); }

    /** Endereço do Selenium Grid. Vazio = execução local com Selenium Manager. */
    public static String remoteUrl() {
        String url = get("remote.url");
        return url == null ? "" : url.trim();
    }

    public static boolean remoto() { return !remoteUrl().isEmpty(); }
}

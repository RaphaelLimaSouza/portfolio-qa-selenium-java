package dev.raphaellima.qa.core;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

/**
 * Cria um WebDriver por thread (ThreadLocal), permitindo execução paralela.
 *
 * <ul>
 *   <li><b>Local:</b> o Selenium Manager baixa o driver correto automaticamente.</li>
 *   <li><b>Remoto:</b> com {@code remote.url} preenchido, a sessão abre no Selenium Grid
 *       (por exemplo, o do {@code docker-compose.yml}).</li>
 * </ul>
 */
public final class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {}

    public static WebDriver iniciar() {
        Navegador navegador = Navegador.de(Config.browser());
        Capabilities opcoes = navegador.opcoes(Config.headless());

        WebDriver driver = Config.remoto() ? remoto(opcoes) : navegador.local(opcoes);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        DRIVER.set(driver);
        return driver;
    }

    public static WebDriver driver() {
        return DRIVER.get();
    }

    public static void encerrar() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }

    private static WebDriver remoto(Capabilities opcoes) {
        try {
            return new RemoteWebDriver(URI.create(Config.remoteUrl()).toURL(), opcoes);
        } catch (MalformedURLException | IllegalArgumentException e) {
            throw new IllegalStateException("remote.url inválida: " + Config.remoteUrl(), e);
        }
    }

    /** Navegadores suportados, cada um com as opções e o driver local correspondentes. */
    private enum Navegador {
        CHROME {
            @Override
            Capabilities opcoes(boolean headless) {
                ChromeOptions o = new ChromeOptions();
                if (headless) o.addArguments("--headless=new");
                o.addArguments("--window-size=1366,768", "--no-sandbox", "--disable-dev-shm-usage");
                return o;
            }

            @Override
            WebDriver local(Capabilities opcoes) {
                return new ChromeDriver((ChromeOptions) opcoes);
            }
        },
        FIREFOX {
            @Override
            Capabilities opcoes(boolean headless) {
                FirefoxOptions o = new FirefoxOptions();
                if (headless) o.addArguments("-headless");
                o.addArguments("--width=1366", "--height=768");
                return o;
            }

            @Override
            WebDriver local(Capabilities opcoes) {
                return new FirefoxDriver((FirefoxOptions) opcoes);
            }
        },
        EDGE {
            @Override
            Capabilities opcoes(boolean headless) {
                EdgeOptions o = new EdgeOptions();
                if (headless) o.addArguments("--headless=new");
                o.addArguments("--window-size=1366,768");
                return o;
            }

            @Override
            WebDriver local(Capabilities opcoes) {
                return new EdgeDriver((EdgeOptions) opcoes);
            }
        };

        abstract Capabilities opcoes(boolean headless);

        abstract WebDriver local(Capabilities opcoes);

        static Navegador de(String nome) {
            try {
                return valueOf(nome.trim().toUpperCase(java.util.Locale.ROOT));
            } catch (IllegalArgumentException | NullPointerException e) {
                throw new IllegalArgumentException(
                        "Navegador não suportado: " + nome + " (use chrome, firefox ou edge)", e);
            }
        }
    }
}

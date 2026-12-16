package dev.raphaellima.qa.core;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;

@Tag("front")
@ExtendWith(ScreenshotOnFailure.class)
public abstract class BaseFrontTest {
    protected WebDriver driver;

    @BeforeEach
    void abrirNavegador() {
        driver = DriverFactory.iniciar();
    }

    @AfterEach
    void fecharNavegador() {
        // O TestWatcher roda antes do @AfterEach, então o screenshot é tirado com o navegador aberto.
        DriverFactory.encerrar();
    }
}

package dev.raphaellima.qa.core;

import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/** Anexa um screenshot ao relatório Allure sempre que um teste de interface falha. */
public class ScreenshotOnFailure implements TestWatcher {
    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        WebDriver driver = DriverFactory.driver();
        if (driver instanceof TakesScreenshot tela) {
            byte[] png = tela.getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Tela no momento da falha", "image/png", new ByteArrayInputStream(png), "png");
        }
    }
}

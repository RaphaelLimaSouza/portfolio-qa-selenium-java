package dev.raphaellima.qa.pages;

import dev.raphaellima.qa.core.Config;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Base dos Page Objects: só esperas explícitas, nada de Thread.sleep. */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.timeout()));
    }

    protected static By testId(String id) {
        return By.cssSelector("[data-testid='" + id + "']");
    }

    protected WebElement visivel(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void clicar(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void escrever(By locator, String texto) {
        WebElement campo = visivel(locator);
        campo.clear();
        campo.sendKeys(texto);
    }

    protected void abrir(String caminho) {
        driver.get(Config.baseUrl() + caminho);
    }

    public String caminhoAtual() {
        return java.net.URI.create(driver.getCurrentUrl()).getPath();
    }

    public void aguardarCaminho(String caminho) {
        wait.until(d -> caminhoAtual().equals(caminho));
    }

    public String textoDoAlerta() {
        return visivel(By.cssSelector(".alert")).getText();
    }
}

package dev.raphaellima.qa.pages;

import io.qameta.allure.Step;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {
    private static final By TITULO = By.tagName("h1");
    private static final By PESQUISAR = testId("pesquisar");
    private static final By BOTAO_PESQUISAR = testId("botaoPesquisar");
    private static final By CARDS = By.cssSelector(".card");
    private static final By LOGOUT = testId("logout");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public String titulo() {
        return visivel(TITULO).getText();
    }

    @Step("Aguardar a área administrativa")
    public HomePage aguardarAreaAdmin() {
        aguardarCaminho("/admin/home");
        return this;
    }

    @Step("Aguardar a loja")
    public HomePage aguardarLoja() {
        aguardarCaminho("/home");
        return this;
    }

    @Step("Pesquisar produto: {termo}")
    public List<String> pesquisar(String termo) {
        escrever(PESQUISAR, termo);
        clicar(BOTAO_PESQUISAR);
        wait.until(d -> d.findElements(CARDS).stream().anyMatch(card -> card.getText().contains(termo)));
        return driver.findElements(CARDS).stream().map(WebElement::getText).toList();
    }

    @Step("Sair do sistema")
    public LoginPage sair() {
        clicar(LOGOUT);
        aguardarCaminho("/login");
        return new LoginPage(driver);
    }
}

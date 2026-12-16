package dev.raphaellima.qa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private static final By EMAIL = testId("email");
    private static final By SENHA = testId("senha");
    private static final By ENTRAR = testId("entrar");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Abrir a tela de login")
    public LoginPage abrir() {
        abrir("/login");
        return this;
    }

    @Step("Entrar com o e-mail {email}")
    public HomePage entrar(String email, String senha) {
        escrever(EMAIL, email);
        escrever(SENHA, senha);
        clicar(ENTRAR);
        return new HomePage(driver);
    }
}

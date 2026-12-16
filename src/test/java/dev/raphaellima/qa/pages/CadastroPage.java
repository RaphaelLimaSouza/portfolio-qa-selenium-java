package dev.raphaellima.qa.pages;

import dev.raphaellima.qa.data.Usuario;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CadastroPage extends BasePage {
    private static final By NOME = testId("nome");
    private static final By EMAIL = testId("email");
    private static final By SENHA = testId("password");
    private static final By ADMIN = testId("checkbox");
    private static final By CADASTRAR = testId("cadastrar");

    public CadastroPage(WebDriver driver) {
        super(driver);
    }

    @Step("Abrir a tela de cadastro")
    public CadastroPage abrir() {
        abrir("/cadastrarusuarios");
        return this;
    }

    @Step("Cadastrar o usuário {usuario.email}")
    public HomePage cadastrar(Usuario usuario) {
        escrever(NOME, usuario.nome());
        escrever(EMAIL, usuario.email());
        escrever(SENHA, usuario.password());
        WebElement admin = visivel(ADMIN);
        if (usuario.isAdmin() != admin.isSelected()) admin.click();
        clicar(CADASTRAR);
        return new HomePage(driver);
    }
}

package dev.raphaellima.qa.tests.front;

import static org.assertj.core.api.Assertions.assertThat;

import dev.raphaellima.qa.api.ServeRestClient;
import dev.raphaellima.qa.core.BaseFrontTest;
import dev.raphaellima.qa.data.Massa;
import dev.raphaellima.qa.data.Usuario;
import dev.raphaellima.qa.pages.HomePage;
import dev.raphaellima.qa.pages.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Epic("Front")
@Feature("Login")
@DisplayName("Front · Login")
class LoginTest extends BaseFrontTest {

    @Test
    void admin_faz_login_e_vai_para_a_area_administrativa() {
        Usuario admin = Massa.admin();
        ServeRestClient.cadastrar(admin);

        HomePage home = new LoginPage(driver).abrir().entrar(admin.email(), admin.password()).aguardarAreaAdmin();

        assertThat(home.titulo()).isEqualTo("Bem Vindo " + admin.nome());
    }

    @Test
    void cliente_faz_login_e_vai_para_a_loja() {
        Usuario cliente = Massa.cliente();
        ServeRestClient.cadastrar(cliente);

        HomePage home = new LoginPage(driver).abrir().entrar(cliente.email(), cliente.password()).aguardarLoja();

        assertThat(home.titulo()).isEqualTo("Serverest Store");
    }

    @Test
    void senha_incorreta_exibe_alerta_e_permanece_no_login() {
        Usuario cliente = Massa.cliente();
        ServeRestClient.cadastrar(cliente);

        LoginPage login = new LoginPage(driver).abrir();
        login.entrar(cliente.email(), "senha-errada");

        assertThat(login.textoDoAlerta()).contains("Email e/ou senha inválidos");
        assertThat(login.caminhoAtual()).isEqualTo("/login");
    }

    @Test
    void logout_volta_para_a_tela_de_login() {
        Usuario admin = Massa.admin();
        ServeRestClient.cadastrar(admin);

        LoginPage login = new LoginPage(driver).abrir()
                .entrar(admin.email(), admin.password())
                .aguardarAreaAdmin()
                .sair();

        assertThat(login.caminhoAtual()).isEqualTo("/login");
    }
}

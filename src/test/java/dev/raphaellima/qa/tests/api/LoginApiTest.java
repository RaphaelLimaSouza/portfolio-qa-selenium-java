package dev.raphaellima.qa.tests.api;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.matchesPattern;

import dev.raphaellima.qa.api.ServeRestClient;
import dev.raphaellima.qa.data.Massa;
import dev.raphaellima.qa.data.Usuario;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("api")
@Epic("API")
@Feature("/login")
@DisplayName("API · /login")
class LoginApiTest {

    @Test
    void credenciais_validas_retornam_token_bearer() {
        Usuario usuario = Massa.cliente();
        ServeRestClient.cadastrar(usuario);

        ServeRestClient.login(usuario.email(), usuario.password()).then()
                .statusCode(200)
                .body("message", equalTo("Login realizado com sucesso"))
                .body("authorization", matchesPattern("^Bearer [\\w-]+\\.[\\w-]+\\.[\\w-]+$"));
    }

    @Test
    void senha_incorreta_retorna_401() {
        Usuario usuario = Massa.cliente();
        ServeRestClient.cadastrar(usuario);

        ServeRestClient.login(usuario.email(), "senha-errada").then()
                .statusCode(401)
                .body("message", equalTo("Email e/ou senha inválidos"));
    }

    @Test
    void campos_obrigatorios_retornam_400() {
        ServeRestClient.login("", "").then()
                .statusCode(400)
                .body("email", equalTo("email não pode ficar em branco"))
                .body("password", equalTo("password não pode ficar em branco"));
    }
}

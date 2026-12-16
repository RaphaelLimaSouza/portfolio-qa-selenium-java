package dev.raphaellima.qa.tests.api;

import static org.hamcrest.Matchers.equalTo;

import dev.raphaellima.qa.api.ServeRestClient;
import dev.raphaellima.qa.data.Massa;
import dev.raphaellima.qa.data.Produto;
import dev.raphaellima.qa.data.Usuario;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("api")
@Epic("API")
@Feature("/produtos")
@DisplayName("API · /produtos (autorização)")
class ProdutosApiTest {

    @Test
    void admin_cadastra_e_exclui_produto() {
        String token = ServeRestClient.token(Massa.admin());

        String id = ServeRestClient.criarProduto(Massa.produto(), token).then()
                .statusCode(201)
                .body("message", equalTo("Cadastro realizado com sucesso"))
                .extract().path("_id");

        ServeRestClient.excluirProduto(id, token).then()
                .statusCode(200)
                .body("message", equalTo("Registro excluído com sucesso"));
    }

    @Test
    void sem_token_retorna_401() {
        ServeRestClient.criarProduto(Massa.produto(), null).then()
                .statusCode(401)
                .body("message", equalTo(
                        "Token de acesso ausente, inválido, expirado ou usuário do token não existe mais"));
    }

    @Test
    void usuario_comum_recebe_403() {
        Usuario cliente = Massa.cliente();
        String token = ServeRestClient.token(cliente);

        ServeRestClient.criarProduto(Massa.produto(), token).then()
                .statusCode(403)
                .body("message", equalTo("Rota exclusiva para administradores"));
    }

    @Test
    void nome_duplicado_retorna_400() {
        String token = ServeRestClient.token(Massa.admin());
        Produto produto = Massa.produto();
        ServeRestClient.criarProduto(produto, token).then().statusCode(201);

        ServeRestClient.criarProduto(produto, token).then()
                .statusCode(400)
                .body("message", equalTo("Já existe produto com esse nome"));
    }
}

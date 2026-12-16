package dev.raphaellima.qa.tests.front;

import static org.assertj.core.api.Assertions.assertThat;

import dev.raphaellima.qa.api.ServeRestClient;
import dev.raphaellima.qa.core.BaseFrontTest;
import dev.raphaellima.qa.data.Massa;
import dev.raphaellima.qa.data.Produto;
import dev.raphaellima.qa.data.Usuario;
import dev.raphaellima.qa.pages.LoginPage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Epic("Front")
@Feature("Loja")
@DisplayName("Front · Loja")
class LojaTest extends BaseFrontTest {

    @Test
    void produto_cadastrado_pela_api_aparece_na_busca_da_loja() {
        // Arrange pela API: rápido e sem depender de outras telas
        Produto produto = Massa.produto();
        ServeRestClient.criarProduto(produto, ServeRestClient.token(Massa.admin())).then().statusCode(201);
        Usuario cliente = Massa.cliente();
        ServeRestClient.cadastrar(cliente);

        // Act + Assert pela interface
        List<String> resultados = new LoginPage(driver).abrir()
                .entrar(cliente.email(), cliente.password())
                .aguardarLoja()
                .pesquisar(produto.nome());

        assertThat(resultados).anyMatch(card -> card.contains(produto.nome()));
    }
}

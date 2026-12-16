package dev.raphaellima.qa.tests.front;

import static org.assertj.core.api.Assertions.assertThat;

import dev.raphaellima.qa.api.ServeRestClient;
import dev.raphaellima.qa.core.BaseFrontTest;
import dev.raphaellima.qa.data.Massa;
import dev.raphaellima.qa.data.Usuario;
import dev.raphaellima.qa.pages.CadastroPage;
import dev.raphaellima.qa.pages.HomePage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Epic("Front")
@Feature("Cadastro de usuário")
@DisplayName("Front · Cadastro")
class CadastroTest extends BaseFrontTest {

    @Test
    void cadastro_de_admin_leva_para_a_area_administrativa() {
        Usuario admin = Massa.admin();

        HomePage home = new CadastroPage(driver).abrir().cadastrar(admin).aguardarAreaAdmin();

        assertThat(home.titulo()).isEqualTo("Bem Vindo " + admin.nome());
    }

    @Test
    void cadastro_de_cliente_leva_para_a_loja() {
        HomePage home = new CadastroPage(driver).abrir().cadastrar(Massa.cliente()).aguardarLoja();

        assertThat(home.titulo()).isEqualTo("Serverest Store");
    }

    @Test
    void email_ja_utilizado_bloqueia_o_cadastro() {
        Usuario existente = Massa.cliente();
        ServeRestClient.cadastrar(existente);

        CadastroPage cadastro = new CadastroPage(driver).abrir();
        cadastro.cadastrar(Massa.cliente().comEmail(existente.email()));

        assertThat(cadastro.textoDoAlerta()).contains("Este email já está sendo usado");
        assertThat(cadastro.caminhoAtual()).isEqualTo("/cadastrarusuarios");
    }
}

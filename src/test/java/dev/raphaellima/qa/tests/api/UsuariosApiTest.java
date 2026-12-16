package dev.raphaellima.qa.tests.api;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.matchesPattern;

import dev.raphaellima.qa.api.ServeRestClient;
import dev.raphaellima.qa.data.Massa;
import dev.raphaellima.qa.data.Usuario;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("api")
@Epic("API")
@Feature("/usuarios")
@DisplayName("API · /usuarios")
class UsuariosApiTest {

    @Nested
    @DisplayName("Cadastro")
    class Cadastro {
        @Test
        void cria_usuario_com_sucesso() {
            ServeRestClient.criarUsuario(Massa.admin()).then()
                    .statusCode(201)
                    .body("message", equalTo("Cadastro realizado com sucesso"))
                    .body("_id", matchesPattern("^[A-Za-z0-9]{16}$"))
                    .time(lessThan(3000L));
        }

        @Test
        void rejeita_email_duplicado() {
            Usuario existente = Massa.cliente();
            ServeRestClient.cadastrar(existente);

            ServeRestClient.criarUsuario(Massa.cliente().comEmail(existente.email())).then()
                    .statusCode(400)
                    .body("message", equalTo("Este email já está sendo usado"));
        }

        @Test
        void valida_formato_do_email() {
            ServeRestClient.criarUsuario(Massa.cliente().comEmail("email-invalido")).then()
                    .statusCode(400)
                    .body("email", equalTo("email deve ser um email válido"));
        }
    }

    @Nested
    @DisplayName("Consulta")
    class Consulta {
        @Test
        void lista_usuarios_respeitando_o_contrato() {
            ServeRestClient.listarUsuarios().then()
                    .statusCode(200)
                    .body(matchesJsonSchemaInClasspath("schemas/listar-usuarios.json"));
        }

        @Test
        void busca_por_id_retorna_os_dados_cadastrados() {
            Usuario cliente = Massa.cliente();
            String id = ServeRestClient.cadastrar(cliente);

            ServeRestClient.buscarUsuario(id).then()
                    .statusCode(200)
                    .body("nome", equalTo(cliente.nome()))
                    .body("email", equalTo(cliente.email()))
                    .body("administrador", equalTo("false"));
        }

        @Test
        void id_inexistente_retorna_400() {
            ServeRestClient.buscarUsuario("AAAAAAAAAAAAAAAA").then()
                    .statusCode(400)
                    .body("message", equalTo("Usuário não encontrado"));
        }
    }

    @Nested
    @DisplayName("Alteração e exclusão")
    class AlteracaoExclusao {
        @Test
        void altera_o_nome_do_usuario() {
            Usuario usuario = Massa.admin();
            String id = ServeRestClient.cadastrar(usuario);

            ServeRestClient.editarUsuario(id, usuario.comNome("Nome Editado QA")).then()
                    .statusCode(200)
                    .body("message", equalTo("Registro alterado com sucesso"));

            ServeRestClient.buscarUsuario(id).then().body("nome", equalTo("Nome Editado QA"));
        }

        @Test
        void exclui_o_usuario_e_ele_deixa_de_existir() {
            String id = ServeRestClient.cadastrar(Massa.admin());

            ServeRestClient.excluirUsuario(id).then()
                    .statusCode(200)
                    .body("message", equalTo("Registro excluído com sucesso"));

            ServeRestClient.buscarUsuario(id).then().statusCode(400);
        }
    }
}

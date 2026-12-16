package dev.raphaellima.qa.api;

import static io.restassured.RestAssured.given;

import dev.raphaellima.qa.core.Config;
import dev.raphaellima.qa.data.Produto;
import dev.raphaellima.qa.data.Usuario;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.Map;

/** Cliente da API do ServeRest. Usado nos testes de API e para preparar dados nos testes de tela. */
public final class ServeRestClient {
    private static final RequestSpecification SPEC = new RequestSpecBuilder()
            .setBaseUri(Config.apiUrl())
            .setContentType(ContentType.JSON)
            .addFilter(new AllureRestAssured())
            .build();

    private ServeRestClient() {}

    public static Response criarUsuario(Object usuario) {
        return given(SPEC).body(usuario).post("/usuarios");
    }

    public static Response buscarUsuario(String id) {
        return given(SPEC).get("/usuarios/{id}", id);
    }

    public static Response listarUsuarios() {
        return given(SPEC).get("/usuarios");
    }

    public static Response editarUsuario(String id, Usuario usuario) {
        return given(SPEC).body(usuario).put("/usuarios/{id}", id);
    }

    public static Response excluirUsuario(String id) {
        return given(SPEC).delete("/usuarios/{id}", id);
    }

    public static Response login(String email, String senha) {
        return given(SPEC).body(Map.of("email", email, "password", senha)).post("/login");
    }

    public static Response criarProduto(Produto produto, String token) {
        RequestSpecification req = given(SPEC).body(produto);
        if (token != null) req.header("Authorization", token);
        return req.post("/produtos");
    }

    public static Response excluirProduto(String id, String token) {
        return given(SPEC).header("Authorization", token).delete("/produtos/{id}", id);
    }

    // ---------- atalhos de preparação (arrange) ----------

    /** Cria o usuário e devolve o _id. Falha cedo se a preparação não funcionar. */
    public static String cadastrar(Usuario usuario) {
        return criarUsuario(usuario).then().statusCode(201).extract().path("_id");
    }

    /** Cadastra o usuário e devolve o token Bearer. */
    public static String token(Usuario usuario) {
        cadastrar(usuario);
        return login(usuario.email(), usuario.password()).then().statusCode(200).extract().path("authorization");
    }
}

<h1 align="center">☕ Portfólio QA · Selenium + Java</h1>

<p align="center">
  Automação <b>Web</b> com Selenium WebDriver e de <b>API</b> com RestAssured, em Java 17 + JUnit 5,<br/>
  relatórios <b>Allure</b> e pipeline no <b>Azure DevOps</b>, contra a aplicação pública <a href="https://serverest.dev">ServeRest</a>.
</p>

<p align="center">
  <a href="https://dev.java"><img src="https://img.shields.io/badge/Java_17-171717?style=for-the-badge&logo=openjdk&logoColor=FE6A00" /></a>
  <a href="https://www.selenium.dev"><img src="https://img.shields.io/badge/Selenium_4-171717?style=for-the-badge&logo=selenium&logoColor=FE6A00" /></a>
  <a href="https://junit.org/junit5"><img src="https://img.shields.io/badge/JUnit_5-171717?style=for-the-badge&logo=junit5&logoColor=FE6A00" /></a>
  <a href="https://rest-assured.io"><img src="https://img.shields.io/badge/RestAssured-171717?style=for-the-badge" /></a>
  <a href="https://allurereport.org"><img src="https://img.shields.io/badge/Allure-171717?style=for-the-badge" /></a>
  <a href="https://maven.apache.org"><img src="https://img.shields.io/badge/Maven-171717?style=for-the-badge&logo=apachemaven&logoColor=FE6A00" /></a>
  <a href="https://azure.microsoft.com/products/devops/pipelines"><img src="https://img.shields.io/badge/Azure_Pipelines-171717?style=for-the-badge&logo=azurepipelines&logoColor=FE6A00" /></a>
</p>

<p align="center">
  <a href="../../actions/workflows/testes.yml"><img src="../../actions/workflows/testes.yml/badge.svg" alt="Status dos testes" /></a>
</p>

---

## 🎯 O que este projeto mostra

| Competência | Onde ver |
|---|---|
| **Page Object Model** com esperas explícitas (zero `Thread.sleep`) | `pages/` |
| **WebDriver por thread** (`ThreadLocal`) e execução **paralela** | `core/DriverFactory.java` + `pom.xml` |
| **Multi-browser** (Chrome, Firefox, Edge) e headless por parâmetro | `-Dbrowser=firefox -Dheadless=false` |
| **Screenshot automático na falha**, anexado ao Allure | `core/ScreenshotOnFailure.java` |
| **Testes de API** com RestAssured + **JSON Schema** | `tests/api/` + `resources/schemas/` |
| **Setup via API** nos testes de tela (rápidos e estáveis) | `api/ServeRestClient.java` |
| **Massa dinâmica** com Datafaker e *records* Java | `data/` |
| **Configuração externa** sobrescrevível por linha de comando | `resources/config.properties` |
| **CI/CD** no Azure DevOps (jobs paralelos, cache, aba *Tests*) e GitHub Actions | `azure-pipelines.yml`, `.github/workflows/` |

## 🗺️ Cenários cobertos

| Suíte | Cenários |
|---|---|
| **Front · Login** | admin vai para a área administrativa · cliente vai para a loja · senha incorreta · logout |
| **Front · Cadastro** | cadastro de admin · cadastro de cliente · e-mail já utilizado |
| **Front · Loja** | produto criado pela API aparece na busca da loja |
| **API · /usuarios** | cadastro · e-mail duplicado · e-mail inválido · contrato (JSON Schema) · busca por id · id inexistente · alteração · exclusão |
| **API · /login** | token Bearer · senha incorreta (401) · campos obrigatórios (400) |
| **API · /produtos** | admin cadastra e exclui · sem token (401) · usuário comum (403) · nome duplicado (400) |

**23 testes** no total: 8 de interface e 15 de API.

## 🏗️ Arquitetura

```
src/test/java/dev/raphaellima/qa/
├── core/      # Config, DriverFactory (ThreadLocal), BaseFrontTest, screenshot na falha
├── pages/     # Page Objects: BasePage, LoginPage, CadastroPage, HomePage
├── api/       # ServeRestClient (RestAssured + filtro do Allure)
├── data/      # records Usuario/Produto + Massa (Datafaker)
└── tests/
    ├── front/ # LoginTest, CadastroTest, LojaTest   → @Tag("front")
    └── api/   # UsuariosApiTest, LoginApiTest, ProdutosApiTest → @Tag("api")
```

## ▶️ Como executar

Requisitos: **Java 17+**, **Maven** e Chrome instalado (o Selenium Manager baixa o driver sozinho).

```bash
mvn test                              # tudo
mvn test -Papi                        # só API
mvn test -Pfront                      # só interface
mvn test -Pfront -Dheadless=false     # vendo o navegador
mvn test -Pfront -Dbrowser=firefox    # outro navegador

mvn allure:serve                      # abre o relatório Allure
```

## ⚙️ Pipeline no Azure DevOps

1. **Pipelines → New pipeline → GitHub** e selecione este repositório.
2. **Existing Azure Pipelines YAML file** → `/azure-pipelines.yml`.
3. Os jobs de API e Front rodam em paralelo. Os resultados aparecem na aba **Tests** e os resultados do Allure ficam em **Artifacts**.

---

<p align="center">
  Feito por <b>Raphael Lima de Souza</b> · QA Sênior & Tech Lead · <a href="https://github.com/RaphaelLimaSouza">GitHub</a>
</p>

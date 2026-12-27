# Changelog

Todas as mudanças relevantes deste projeto. O formato segue o [Keep a Changelog](https://keepachangelog.com/pt-BR/1.1.0/)
e o versionamento segue o [SemVer](https://semver.org/lang/pt-BR/).

## [1.1.0] - 2026-12-27

### Adicionado
- Execução remota no **Selenium Grid** com `-Dremote.url`, sem mudar o código dos testes.
- `docker-compose.yml` com Grid local (hub + nós de Chrome e Firefox) e acesso por VNC no navegador.
- Configuração por **variável de ambiente** (`BROWSER`, `REMOTE_URL`...), além de `-D` e `config.properties`.
- GitHub Actions com **matriz Chrome/Firefox** e job dedicado ao Grid em Docker.
- **Relatório Allure publicado no GitHub Pages**, com histórico entre execuções.
- **Dependabot** semanal para Maven e GitHub Actions.
- **Maven Enforcer** validando Java 21+ e Maven 3.9+.
- `.editorconfig`, `CONTRIBUTING.md` com padrão de commits e este changelog.

### Alterado
- Projeto migrado para **Java 21 (LTS)**, no GitHub Actions e no Azure DevOps.
- `DriverFactory` reorganizada em um `enum` de navegadores, com mensagem clara para navegador inválido.

## [1.0.0] - 2026-12-15

### Adicionado
- 23 testes: 8 de interface (Selenium) e 15 de API (RestAssured) contra o ServeRest.
- Page Object Model, WebDriver por thread e execução paralela com JUnit 5.
- Validação de contrato com JSON Schema, massa dinâmica com Datafaker e screenshot na falha.
- Pipelines no Azure DevOps e no GitHub Actions com resultados do Allure.

[1.1.0]: https://github.com/RaphaelLimaSouza/portfolio-qa-selenium-java/releases/tag/v1.1.0
[1.0.0]: https://github.com/RaphaelLimaSouza/portfolio-qa-selenium-java/commits/main

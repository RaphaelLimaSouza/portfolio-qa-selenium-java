# Como contribuir

Obrigado pelo interesse! Este é um projeto de portfólio, mas segue o mesmo fluxo que eu uso em times reais.

## Fluxo de trabalho

1. Crie uma branch a partir da `main`: `feat/nome-curto`, `fix/nome-curto` ou `docs/nome-curto`.
2. Faça commits pequenos, cada um com uma única intenção.
3. Rode os testes antes de abrir o PR:
   ```bash
   mvn test -Papi
   mvn test -Pfront
   ```
4. Abra um Pull Request descrevendo **o que mudou** e **por quê**. O pipeline precisa estar verde.

## Padrão de commits

O projeto segue o [Conventional Commits](https://www.conventionalcommits.org/pt-br/v1.0.0/):

| Tipo | Quando usar | Exemplo |
|---|---|---|
| `feat` | nova capacidade ou novo cenário de teste | `feat(front): cenário de busca sem resultado` |
| `fix` | correção de teste, seletor ou configuração | `fix(pages): espera explícita no botão de login` |
| `refactor` | melhoria de código sem mudar comportamento | `refactor(core): extrai criação de opções do navegador` |
| `test` | ajuste em testes existentes | `test(api): valida contrato de /produtos` |
| `ci` | pipelines (GitHub Actions, Azure DevOps) | `ci: matriz Chrome/Firefox` |
| `build` | Maven, dependências, versão do Java | `build: migra para Java 21` |
| `docs` | README, guias e comentários | `docs: como rodar no Selenium Grid` |
| `chore` | tarefas de manutenção | `chore(docker): atualiza imagens do Grid` |

## Boas práticas adotadas nos testes

- **Nada de `Thread.sleep`**: só esperas explícitas (`WebDriverWait`) nos Page Objects.
- **Testes independentes**: cada teste cria a própria massa (Datafaker) e não depende da ordem de execução.
- **Setup pela API, validação pela tela**: o que não é o foco do cenário é preparado via API, para ganhar velocidade e estabilidade.
- **Um WebDriver por thread**: obrigatório para a execução paralela funcionar.
- **Seletores estáveis**: prioridade para `data-testid`; XPath só quando não há alternativa.
- **Asserções legíveis** com AssertJ e nomes de teste que descrevem o comportamento esperado.

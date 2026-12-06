# Suite Selenide 131591

Suite independente das US9–US12, com Selenide, Page Factory, Page Objects, JUnit 6 e Allure.

Executar com JDK 23 e Chrome instalado:

```bash
mvn clean test
mvn allure:report
```

Os resultados Allure são escritos em `target/allure-results`. A página de relatório é gerada em `target/site/allure-maven-plugin` e arquivada pela CI em `reports/TestSuite_131591_YYYYMMDD/`.

Os testes executam as opções do lobby e verificam a transição observável. A US10 confirma o título da página de criação de torneios e a US12 confirma a rota `/t/`. Não simulam dois jogadores, não criam um torneio efetivo nem garantem que o matchmaking encontra adversário.

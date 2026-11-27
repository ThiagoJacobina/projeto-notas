#  Projeto Notas — Testes Automatizados de Unidade (JUnit 5 + JaCoCo)

Projeto desenvolvido para a disciplina de **Engenharia de Software III (ADS.25)** do **Instituto Federal do Piauí (IFPI) — Campus Corrente**, ministrada pelo **Prof. Dr. Misael Costa Júnior**.

O objetivo desta atividade prática é aplicar técnicas de projeto de casos de teste (Particionamento de Equivalência, Análise de Valor Limite e Tabela de Decisão) para implementar e validar regras de negócio acadêmicas em Java, utilizando **JUnit 5** para automação e **JaCoCo** para análise de cobertura de código.

## 🛠️ Tecnologias Utilizadas

* **Java 17**

* **Apache Maven** (gerenciamento de dependências e build)

* **JUnit 5 (Jupiter 5.10.2)** (framework de testes automatizados de unidade)

* **JaCoCo (0.8.12)** (análise de cobertura de instruções e ramos)

* **IntelliJ IDEA** (IDE de desenvolvimento)

##  Estrutura do Projeto

```
projeto-notas/
 ├── pom.xml                                              # Configurações do Maven, JUnit 5 e JaCoCo
 ├── README.md                                            # Documentação do projeto e casos de teste
 └── src/
      ├── main/
      │    └── java/
      │         └── br/edu/ifpi/
      │              └── ResultadoAluno.java              # Classe com as regras de negócio
      └── test/
           └── java/
                └── br/edu/ifpi/
                     └── ResultadoAlunoTest.java          # Suíte de testes automatizados

```

##  Funcionalidades Implementadas

A classe `ResultadoAluno` contém a regra original da aula anterior e três novas funcionalidades desenvolvidas nos desafios:

1. **`classificar(double nota)`** *(Original preservada)*: Retorna `"Aprovado"` se a nota for maior ou igual a $7,0$, ou `"Reprovado"` caso contrário.

2. **`calcularMedia(double nota1, double nota2)`** *(Desafio 01)*: Calcula e retorna a média aritmética simples entre duas notas válidas ($0$ a $10$).

3. **`classificarDesempenho(double media)`** *(Desafio 02)*: Classifica o desempenho do estudante em quatro faixas:

   * $0 \le \text{média} < 5,0 \rightarrow$ `"Insuficiente"`

   * $5,0 \le \text{média} < 7,0 \rightarrow$ `"Regular"`

   * $7,0 \le \text{média} < 9,0 \rightarrow$ `"Bom"`

   * $9,0 \le \text{média} \le 10,0 \rightarrow$ `"Excelente"`

4. **`verificarAprovacao(double media, double frequencia, boolean atividadesEntregues)`** *(Desafio 03)*: Retorna `true` somente se o aluno atender simultaneamente aos três critérios: $\text{média} \ge 7,0$, $\text{frequência} \ge 75\%$ e atividades obrigatórias entregues (`true`).

##  Planejamento dos Casos de Teste

Todos os testes automatizados em `ResultadoAlunoTest.java` foram estruturados seguindo o padrão **AAA (Arrange, Act, Assert)**.

### 1. Desafio 01 — Cálculo da Média (`calcularMedia`)

| Caso | Nota 1 | Nota 2 | Resultado Esperado | Objetivo / Justificativa | 
| ----- | ----- | ----- | ----- | ----- | 
| **CT01** | `8.0` | `8.0` | `8.0` | Verificar cálculo com duas notas iguais | 
| **CT02** | `6.0` | `8.0` | `7.0` | Verificar cálculo com duas notas diferentes | 
| **CT03** | `7.5` | `8.0` | `7.75` | Verificar precisão com valores decimais | 
| **CT04** | `0.0` | `10.0` | `5.0` | Verificar extremos válidos do domínio ($0$ e $10$) | 

### 2. Desafio 02 — Classificação de Desempenho (`classificarDesempenho`)

Aplicação combinada de **Particionamento de Equivalência** (representantes de cada faixa) e **Análise de Valor Limite** (fronteiras entre faixas com precisão de uma casa decimal):

| Caso | Média | Resultado Esperado | Técnica Aplicada | 
| ----- | ----- | ----- | ----- | 
| **CT01** | `3.0` | `"Insuficiente"` | Particionamento de Equivalência ($0 \le \text{média} < 5$) | 
| **CT02** | `6.0` | `"Regular"` | Particionamento de Equivalência ($5 \le \text{média} < 7$) | 
| **CT03** | `8.0` | `"Bom"` | Particionamento de Equivalência ($7 \le \text{média} < 9$) | 
| **CT04** | `9.5` | `"Excelente"` | Particionamento de Equivalência ($9 \le \text{média} \le 10$) | 
| **CT05** | `4.9` | `"Insuficiente"` | Análise de Valor Limite (imediatamente abaixo de $5,0$) | 
| **CT06** | `5.0` | `"Regular"` | Análise de Valor Limite (fronteira exata de $5,0$) | 
| **CT07** | `6.9` | `"Regular"` | Análise de Valor Limite (imediatamente abaixo de $7,0$) | 
| **CT08** | `7.0` | `"Bom"` | Análise de Valor Limite (fronteira exata de $7,0$) | 
| **CT09** | `8.9` | `"Bom"` | Análise de Valor Limite (imediatamente abaixo de $9,0$) | 
| **CT10** | `9.0` | `"Excelente"` | Análise de Valor Limite (fronteira exata de $9,0$) | 

### 3. Desafio 03 — Aprovação Acadêmica (`verificarAprovacao`)

Aplicação da **Tabela de Decisão** completa para 3 condições booleanas independentes ($2^3 = 8$ regras):

| Regra | Média $\ge 7,0$? | Frequência $\ge 75\%$? | Atividades Entregues? | Aprovado? (Saída Esperada) | 
| ----- | ----- | ----- | ----- | ----- | 
| **R1** | V | V | V | **`true`** | 
| **R2** | V | V | F | **`false`** | 
| **R3** | V | F | V | **`false`** | 
| **R4** | V | F | F | **`false`** | 
| **R5** | F | V | V | **`false`** | 
| **R6** | F | V | F | **`false`** | 
| **R7** | F | F | V | **`false`** | 
| **R8** | F | F | F | **`false`** | 

## 📊 Análise de Cobertura e Discussão dos Resultados

* **Cobertura de Código (JaCoCo):** Com a suíte completa executada, o relatório do JaCoCo atinge **100% de cobertura de instruções e 100% de cobertura de ramos** em todos os métodos da classe `ResultadoAluno`.

* **Cobertura vs. Eficácia (Desafio Extra):** Durante a prática, testou-se a alteração proposital de `if (media < 5.0)` para `if (media <= 5.0)`. Observou-se que, utilizando apenas os 4 casos de equivalência (`3.0`, `6.0`, `8.0`, `9.5`), todos os testes passavam e a cobertura continuava em 100%, mas o defeito permanecia oculto. Somente com a inclusão do **valor limite `5.0`** o teste falhou e denunciou o erro. Isso demonstra que **alta cobertura de código não garante ausência de defeitos**, sendo indispensável o uso de técnicas de fronteira para criar oráculos eficazes.

##  Como Executar os Testes e Gerar o Relatório

1. Abra o terminal na pasta raiz do projeto (`projeto-notas/`).

2. Execute o ciclo de verificação do Maven:

   ```
   mvn clean verify
   
   ```

3. Para visualizar o relatório detalhado de cobertura gerado pelo **JaCoCo**, abra o arquivo `target/site/jacoco/index.html` no seu navegador ou execute:

   * **Windows (PowerShell):**

     ```
     Start-Process .\target\site\jacoco\index.html
     
     ```

   * **Linux / macOS:**

     ```
     open target/site/jacoco/index.html
     
     ```

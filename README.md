# 🏨 Sistema de Gerenciamento de Hotel

Projeto acadêmico desenvolvido em **Java** para a disciplina de **Design Patterns**, ministrada pelo professor Venson.

O sistema demonstra o uso de dois padrões de projeto — **Builder** e **Decorator** — em um fluxo simples de reserva de hospedagem. A aplicação é executada no console e não utiliza banco de dados.

## Tecnologias e pré-requisitos

- Java 17 (versão de compatibilidade configurada no Maven)
- JDK 17 ou superior
- Maven
- IntelliJ IDEA (opcional, recomendado para executar o projeto)
- Git e GitHub para versionamento

## Funcionalidades implementadas

- Criação de hóspedes e quartos.
- Construção de reservas com hóspede, quarto, datas de entrada e saída e quantidade de pessoas.
- Validação dos dados obrigatórios da reserva pelo Builder.
- Cálculo da quantidade de diárias e do custo básico da hospedagem.
- Inclusão opcional de café da manhã e estacionamento com Decorator.
- Combinação dinâmica de serviços adicionais sem modificar a classe da hospedagem básica.

## Padrões de projeto

### 1. Builder — Construção de reservas

**Problema:** uma reserva reúne vários dados e precisa ser criada de maneira legível, com validações antes de ser utilizada.

**Solução:** a classe `Reserva` possui a classe interna `Reserva.Builder`, que configura os campos por métodos encadeados e finaliza a construção com `build()`.

**Classes envolvidas:**

- `Hospede`: dados do hóspede.
- `Quarto`: número, categoria e valor da diária.
- `Reserva`: representa a reserva e oferece o Builder.
- `Reserva.Builder`: reúne os dados e valida as informações para criar a reserva.

**Exemplo:**

```java
Reserva reserva = new Reserva.Builder()
        .comHospede(hospede)
        .comQuarto(quarto)
        .comDataEntrada(LocalDate.of(2026, 12, 10))
        .comDataSaida(LocalDate.of(2026, 12, 13))
        .comQuantidadePessoas(2)
        .build();
```

A implementação verifica a presença de hóspede, quarto e datas, se a saída ocorre após a entrada e se a quantidade de pessoas é positiva.

### 2. Decorator — Serviços adicionais da hospedagem

**Problema:** o hotel precisa oferecer serviços opcionais sem criar uma subclasse diferente para cada combinação (por exemplo, hospedagem com café, com estacionamento ou com ambos).

**Solução:** todas as modalidades implementam a interface `Hospedagem`. Os Decorators envolvem outra `Hospedagem` e acrescentam valor e descrição, preservando os serviços já adicionados.

| Classe | Papel no padrão | Responsabilidade |
|---|---|---|
| `Hospedagem` | Component | Define `calcularCusto()` e `getDescricao()` |
| `HospedagemBasica` | ConcreteComponent | Calcula diárias × valor do quarto |
| `HospedagemDecorator` | Decorator | Mantém e delega para uma `Hospedagem` envolvida |
| `CafeDaManhaDecorator` | ConcreteDecorator | Acrescenta R$ 30,00 por diária |
| `EstacionamentoDecorator` | ConcreteDecorator | Acrescenta R$ 20,00 por diária |

**Exemplo:**

```java
Hospedagem hospedagem = new HospedagemBasica(reserva);
hospedagem = new CafeDaManhaDecorator(hospedagem, reserva.getQuantidadeDiarias());
hospedagem = new EstacionamentoDecorator(hospedagem, reserva.getQuantidadeDiarias());

System.out.println(hospedagem.getDescricao());
System.out.println(hospedagem.calcularCusto());
```

A quantidade de diárias é passada a cada Decorator, de acordo com a implementação atual.

### Integração entre os padrões

O **Builder** cria a `Reserva`. Em seguida, a `HospedagemBasica` utiliza essa reserva para calcular o valor original, e os **Decorators** adicionam serviços opcionais. Assim, construção de objetos e composição de serviços ficam em responsabilidades separadas.

## Estrutura principal do projeto

```text
hotel-design-patterns/
├── src/
│   └── main/
│       └── java/
│           └── br/com/hotel/
│               ├── model/
│               │   ├── Hospede.java
│               │   ├── Quarto.java
│               │   └── Reserva.java
│               ├── decorator/
│               │   ├── Hospedagem.java
│               │   ├── HospedagemBasica.java
│               │   ├── HospedagemDecorator.java
│               │   ├── CafeDaManhaDecorator.java
│               │   └── EstacionamentoDecorator.java
│               └── Main.java
├── pom.xml
├── .gitignore
└── README.md
```

*Árvore resumida dos arquivos principais; arquivos auxiliares de documentação de pacotes podem também existir.*

## Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/SabinexX/hotel-design-patterns.git
   ```
2. Abra o diretório `hotel-design-patterns` no IntelliJ IDEA.
3. Aguarde a importação/sincronização do projeto Maven.
4. Abra `src/main/java/br/com/hotel/Main.java`.
5. Execute o método `main()` pela IDE.

A aplicação apresenta a reserva de demonstração e calcula o valor da hospedagem com diferentes combinações de adicionais.

### Alternativa via terminal (Sem IDE)
A partir da raiz do projeto:

```bash
mvn compile
java -cp target/classes br.com.hotel.Main
```
## Exemplo de execução e verificação manual

O cenário utilizado em `Main.java` cria uma reserva de **10/12/2026 a 13/12/2026** (3 diárias), no quarto **Luxo**, com diária de **R$ 300,00**.

| Cenário | Cálculo | Valor esperado e observado |
|---|---|---:|
| Sem adicionais | 3 × R$ 300,00 | R$ 900,00 |
| Somente café da manhã | R$ 900,00 + 3 × R$ 30,00 | R$ 990,00 |
| Somente estacionamento | R$ 900,00 + 3 × R$ 20,00 | R$ 960,00 |
| Café da manhã e estacionamento | R$ 900,00 + R$ 90,00 + R$ 60,00 | R$ 1.050,00 |

Os quatro cenários foram executados manualmente no console, com os valores esperados, e a aplicação terminou com **exit code 0**. Isso não substitui testes automatizados, que não são apresentados aqui como implementados.

## Histórico de desenvolvimento e refatoração

O repositório utiliza **Issues, branches, commits e Pull Requests** para registrar as etapas do trabalho.

- **Issue #1 / Pull Request #2:** estrutura inicial e configuração do projeto.
- **Issues #4 e #6:** implementações iniciais de Factory Method e Strategy.
- **Issue #8:** adequação do projeto aos padrões exigidos oficialmente.
- **Issue #9:** implementação do Builder, integrada à branch principal.
- **Issue #11 / Pull Request #12:** implementação do Decorator, integração à classe `Main` e integração à branch principal concluída.

**Registro da correção de rumo:** a primeira versão adotou Factory Method e Strategy. Após a conferência das orientações oficiais da atividade, essas implementações foram retiradas da versão atual, e o projeto foi refatorado para utilizar **Builder e Decorator**. O histórico dos commits e Pull Requests anteriores foi preservado para documentar a evolução do trabalho.

## Uso de inteligência artificial

Foi utilizado **ChatGPT, modelo GPT-6 (OpenAI)**, como apoio **na Parte 1** do projeto: interpretação e organização dos requisitos, planejamento das Issues e branches, explicações sobre Builder e Decorator, sugestões de código Java, apoio à integração dos padrões, elaboração de cenários de teste manual e redação/revisão da documentação. As saídas foram incorporadas e executadas no ambiente de desenvolvimento, com conferência manual dos resultados.

**As próximas etapas deverão respeitar as regras específicas da disciplina.** Este registro não declara uso de IA em etapas nas quais ele seja proibido.



Na contribuição de **Filipe Belmiro ** foi utilizado **Claude (Anthropic)** como apoio em: interpretação dos requisitos da Parte 1, planejamento da revisão de código (remoção do pacote `service` não utilizado e inclusão dos métodos `toString()` nas entidades), orientação sobre o fluxo de Git/Pull Request e revisão do texto do README. Todo o código foi lido, compilado e executado manualmente antes do commit, com conferência dos resultados.
## Integrantes e contribuições

### Etapa 1 - Desenvolvimento do sistema de hotel

| Integrante | Contribuições |
|---|---|
| Bruno Sabino | Configuração do projeto, organização do GitHub, implementação dos padrões Builder e Decorator, integração na Main, testes manuais e documentação, com auxílio de IA declarado neste README. |
| Filipe Belmiro | Remoção do pacote `service` não utilizado e adição do método `toString()` nas entidades `Hospede`, `Quarto` e `Reserva`, para facilitar a depuração. Uso de IA declarado e autorizado. |
| Rafael Marques | Sem contribuições registradas nesta etapa. |

## Extensão do sistema — Parte 2

### Objetivo da extensão

A segunda etapa tem como objetivo evoluir o sistema de gerenciamento de hotel desenvolvido na Parte 1, demonstrando, na prática, como os padrões Builder e Decorator permitem incorporar novos requisitos sem reconstruir a aplicação.

Foram introduzidos dois requisitos: a possibilidade de contratar lavanderia como serviço adicional e a identificação do tipo de reserva, acompanhada de novas regras de negócio.

| Recurso | Parte 1 | Parte 2 |
| --- | --- | --- |
| Construção da reserva | Hóspede, quarto, datas e quantidade de pessoas | Inclusão do tipo de reserva |
| Validação | Dados obrigatórios, datas e quantidade de pessoas | Validação do tipo e regra de lua de mel |
| Serviços adicionais | Café da manhã e estacionamento | Inclusão da lavanderia |
| Representação textual | Dados originais da reserva | Inclusão do tipo de reserva |

### 1. Extensão do Decorator — Serviço de lavanderia

**Requisito:** disponibilizar um novo serviço opcional de lavanderia, com acréscimo de R$ 20,00 por diária.

**Solução adotada:** introdução da classe `LavanderiaDecorator` como um novo ConcreteDecorator. Assim como os adicionais existentes, ela envolve uma instância de `Hospedagem`, acrescentando seu próprio custo e sua descrição ao resultado da hospedagem envolvida.

A implementação preserva a interface comum e permite combinar os serviços dinamicamente, sem criar uma classe específica para cada combinação de adicionais.

#### Exemplo de utilização

```java
Hospedagem hospedagem = new HospedagemBasica(reserva);
hospedagem = new LavanderiaDecorator(
        hospedagem, reserva.getQuantidadeDiarias());

System.out.println(hospedagem.getDescricao());
System.out.println(hospedagem.calcularCusto());
```

#### Composição dos serviços

```mermaid
flowchart TD
    A[LavanderiaDecorator] --> B[EstacionamentoDecorator]
    B --> C[CafeDaManhaDecorator]
    C --> D[HospedagemBasica]
```

Cada camada delega o cálculo à hospedagem que envolve e acrescenta o valor do próprio serviço. O custo final corresponde à soma da hospedagem básica e dos adicionais selecionados.

**Benefício arquitetural:** a extensão exemplifica o princípio Open/Closed (aberto para extensão e fechado para modificação), pois um novo serviço pode ser incorporado sem alterar a lógica de cálculo da hospedagem básica.

### 2. Extensão do Builder — Tipo de reserva

**Requisito:** permitir a identificação do tipo de reserva e impedir a criação de reservas incompatíveis com as novas regras de negócio.

**Solução adotada:** inclusão do atributo `tipoReserva` na classe `Reserva` e na classe interna `Reserva.Builder`, preservando a construção por métodos encadeados.

| Elemento | Responsabilidade |
| --- | --- |
| `private final String tipoReserva` | Armazenar o tipo na reserva construída |
| `comTipoReserva(String tipoReserva)` | Configurar o atributo durante a construção |
| `getTipoReserva()` | Consultar o tipo após a construção |
| `build()` | Validar os dados antes de criar a reserva |
| `toString()` | Incluir o tipo na representação textual |

#### Novas regras de negócio

1. O tipo de reserva é obrigatório: valores nulos, vazios ou compostos somente por espaços são rejeitados.
2. Uma reserva do tipo `Lua de mel` exige exatamente duas pessoas. A comparação não diferencia letras maiúsculas de minúsculas.

As validações anteriores de hóspede, quarto, datas e quantidade de pessoas permanecem presentes.

```java
if (tipoReserva == null || tipoReserva.trim().isEmpty()) {
    throw new IllegalArgumentException(
            "O tipo de reserva não pode ser vazio.");
}

if ("Lua de mel".equalsIgnoreCase(tipoReserva)
        && quantidadePessoas != 2) {
    throw new IllegalArgumentException(
            "Uma reserva de Lua de mel exige exatamente 2 pessoas.");
}
```

#### Exemplo de construção válida

```java
Reserva reserva = new Reserva.Builder()
        .comHospede(hospede)
        .comQuarto(quarto)
        .comDataEntrada(LocalDate.of(2026, 12, 10))
        .comDataSaida(LocalDate.of(2026, 12, 13))
        .comQuantidadePessoas(2)
        .comTipoReserva("Lua de mel")
        .build();
```

**Benefício arquitetural:** a construção permanece legível e as validações ficam centralizadas no Builder. O construtor privado recebe os dados já validados, e o novo atributo é armazenado como `final`.

**Impacto na compatibilidade:** como o tipo passou a ser obrigatório, todos os pontos de criação de reservas, incluindo a classe `Main`, precisam informar um tipo válido antes de chamar `build()`. O código não restringe os tipos a uma lista predefinida e não associa tarifas diferentes ao tipo informado.

### 3. Integração das extensões

```mermaid
flowchart LR
    A[Reserva.Builder] --> B{Dados válidos?}
    B -->|Não| C[Exceção]
    B -->|Sim| D[Reserva]
    D --> E[HospedagemBasica]
    E --> F[Decorators opcionais]
    F --> G[Descrição e custo final]
```

O Builder é responsável pela criação e validação da reserva. O Decorator atua posteriormente, compondo os serviços da hospedagem. O tipo de reserva não interfere diretamente no cálculo dos adicionais, mantendo as responsabilidades separadas.

### 4. Verificação funcional e resultados esperados

Para reproduzir os cenários, utilize uma reserva válida de três diárias, com valor de R$ 300,00 por diária.

```bash
git clone -b feature/extensao-parte2 https://github.com/brunotesckemartins/hotel-design-patterns.git
cd hotel-design-patterns
mvn compile
java -cp target/classes br.com.hotel.Main
```

Pré-requisitos: JDK 17 ou superior e Maven.

#### Cenários do Decorator

| ID | Serviços selecionados | Cálculo | Valor esperado |
| --- | --- | --- | ---: |
| D01 | Nenhum | 3 × 300 | R$ 900,00 |
| D02 | Café da manhã | 900 + 90 | R$ 990,00 |
| D03 | Estacionamento | 900 + 60 | R$ 960,00 |
| D04 | Lavanderia | 900 + 60 | R$ 960,00 |
| D05 | Café e estacionamento | 900 + 90 + 60 | R$ 1.050,00 |
| D06 | Café e lavanderia | 900 + 90 + 60 | R$ 1.050,00 |
| D07 | Estacionamento e lavanderia | 900 + 60 + 60 | R$ 1.020,00 |
| D08 | Todos os adicionais | 900 + 90 + 60 + 60 | R$ 1.110,00 |

Além do custo, deve-se conferir se a descrição retornada por `getDescricao()` contempla todos os serviços selecionados.

#### Cenários do Builder

Considerando os demais campos válidos:

| ID | Tipo de reserva | Pessoas | Resultado esperado |
| --- | --- | ---: | --- |
| B01 | `Convencional` | 1 | Reserva criada |
| B02 | `null` | 2 | `IllegalArgumentException` |
| B03 | String vazia | 2 | `IllegalArgumentException` |
| B04 | Somente espaços | 2 | `IllegalArgumentException` |
| B05 | `Lua de mel` | 2 | Reserva criada |
| B06 | `Lua de mel` | 1 | `IllegalArgumentException` |
| B07 | `Lua de mel` | 3 | `IllegalArgumentException` |
| B08 | `LUA DE MEL` | 2 | Reserva criada |
| B09 | `LUA DE MEL` | 3 | `IllegalArgumentException` |

Nas reservas válidas, deve-se conferir também se `getTipoReserva()` retorna o valor informado e se `toString()` inclui esse valor.

> Os cenários constituem um roteiro de verificação manual e apresentam resultados esperados com base nas implementações descritas. Não representam testes executados ou aprovados nesta revisão. Alguns cenários podem exigir adaptação da demonstração em `Main.java`.

### 5. Considerações finais da Parte 2

As extensões ilustram duas formas complementares de evolução de software: ampliar os dados e as regras de construção de um objeto por meio do Builder e acrescentar serviços por composição com Decorator. A estrutura existente foi aproveitada, evitando a necessidade de criar subclasses para todas as combinações de hospedagem ou distribuir as novas validações por diferentes pontos da aplicação.


### Integrantes e contribuições — Etapa 2

| Integrante | Contribuições |
| --- | --- |
| Tiago Fritzen Palácio | Extensão do padrão Decorator com a implementação de `LavanderiaDecorator`. |
| Bruno Sebastião Tescke Martins | Extensão do padrão Builder com a inclusão de `tipoReserva`, novas validações e criação do Pull Request. |
| Luiz Fillipy Vefago Binatti | Revisão e organização da documentação técnica, detalhamento das extensões do Builder e Decorator, documentação das regras de negócio, elaboração de exemplos de utilização e cenários de verificação, atualização das instruções de execução e consolidação das contribuições da equipe. |

### Repositórios da Etapa 2

- [Repositório original](https://github.com/SabinexX/hotel-design-patterns)
- [Fork com as contribuições da equipe — feature/extensao-parte2](https://github.com/brunotesckemartins/hotel-design-patterns/tree/feature/extensao-parte2)

As alterações realizadas no código e na documentação podem ser verificadas pelo histórico de commits e Pull Requests dos respectivos repositórios.

### Uso de inteligência artificial

Foi utilizado ChatGPT (OpenAI) como apoio à organização e redação da documentação da Etapa 2.

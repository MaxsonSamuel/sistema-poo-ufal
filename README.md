# EstoqueFácil — gestão de loja e estoque

Sistema de informação em **Java** para uma loja pequena: cadastra produtos, clientes e vendas,
controla o estoque, aplica descontos e gera relatórios. Projeto Final de **Programação Orientada a
Objetos** — UFAL, Campus Arapiraca (Prof. Patrick H. S. Brito).

## Funcionalidades

- **CRUD** de produtos (duráveis e perecíveis), clientes (comum e VIP) e consulta de vendas.
- **Venda**: monta um carrinho, valida estoque e validade, aplica o *melhor desconto* disponível,
  baixa o estoque e grava a venda.
- **Alerta automático** de estoque baixo ao final da venda.
- **Relatório**: faturamento, descontos concedidos, valor em estoque, mais vendidos e estoque baixo.
- **Busca com filtro** de produtos por nome.
- Dados **persistidos em arquivo**: ao reabrir o programa, tudo continua lá.

## Como executar

Requisito: **JDK 17 ou superior**.

Com Maven:

```bash
mvn test                       # roda os testes JUnit
mvn -q compile exec:java       # executa o sistema
```

Sem Maven:

```bash
mkdir out
javac -encoding UTF-8 -d out $(find src/main -name "*.java")
java -Dfile.encoding=UTF-8 -cp out br.ufal.loja.Main
```

Os dados ficam na pasta `dados/` (criada na primeira gravação; ignorada pelo Git).
Para começar do zero, apague essa pasta.

## Arquitetura (MVC)

| Camada | Pacote | Responsabilidade |
|---|---|---|
| Modelo | `model.dominio` | Entidades e regras próprias de cada uma (`Produto`, `Cliente`, `Venda`, `Carrinho`...) |
| Modelo | `model.desconto`, `model.estoque`, `model.fabrica` | Padrões Strategy, Observer e Factory Method |
| Modelo | `model.servico` | Regras que envolvem várias entidades (`VendaServico`, `RelatorioServico`) |
| Modelo | `model.persistencia` | Repositórios (acesso a dados isolado) |
| Modelo | `model.excecao` | Exceções do domínio |
| Controlador | `controller` | Recebe a ação da visão e coordena o modelo |
| Visão | `view` | Console: só lê entrada e exibe saída |

Regras de dependência: a **visão** só conhece **controladores**; nenhuma regra de negócio fica na
visão; a visão nunca acessa repositórios. O `Main` apenas monta os objetos e inicia o menu.

Diagramas em [`docs/`](docs): `diagrama-classes-model.png` (completo, com padrões coloridos),
`diagrama-classes-nucleo.png` (núcleo) e `diagrama-mvc.png` (camadas). Os arquivos `.dot`/`.svg`
são o código-fonte dos diagramas (Graphviz).

## Orientação a objetos

- **Herança justificada**: `Produto` (abstrata) → `ProdutoDuravel` e `ProdutoPerecivel`. O perecível
  tem regras próprias (validade, promoção automática perto do vencimento, não vende vencido).
- **Polimorfismo**: `precoVenda()` e `podeSerVendido()` agem de forma diferente conforme o tipo, e
  `Carrinho`/`ItemVenda`/views usam apenas `Produto`.
- **Interfaces**: `Identificavel`, `Repositorio`, `DescontoStrategy`, `EstoqueObserver`, `ProdutoCriador`.
- **Encapsulamento**: atributos privados; validação dentro da própria classe (construtores e setters
  lançam `DadosInvalidosException`); identificadores imutáveis; listas devolvidas como cópias
  imutáveis; `ItemVenda` guarda uma cópia do preço e do nome para o histórico não mudar.

## Padrões de projeto

| Padrão | Classes | Por quê |
|---|---|---|
| **Strategy** | `DescontoStrategy`, `SemDesconto`, `DescontoClienteVip`, `DescontoPorQuantidade`, `VendaServico` | Cada regra de desconto é uma classe; novas regras entram sem alterar `VendaServico`. |
| **Observer** | `ControleEstoque` (subject), `EstoqueObserver`, `AlertaEstoqueBaixo` | O estoque avisa quem estiver interessado sem conhecer a visão. |
| **Factory Method** | `ProdutoCriador`, `CriadorDuravel`, `CriadorPerecivel`, `TipoProduto` | O cadastro não usa `new` nas subclasses; cada criador sabe montar seu tipo. |

## Exceções

Hierarquia verificada com raiz em `LojaException`: `DadosInvalidosException`,
`EntidadeNaoEncontradaException`, `EstoqueInsuficienteException` e `PersistenciaException`.
São lançadas no modelo e **tratadas em um único ponto**: `TelaBase.executar(...)`, que mostra a
mensagem ao usuário e mantém o programa rodando. Nenhum erro é engolido e exceções não são usadas
para controle de fluxo normal.

## Persistência

`RepositorioArquivo<T, ID>` mantém os dados em memória e grava por serialização Java a cada
alteração (escreve em arquivo temporário e então substitui o original). `ProdutoRepositorio`,
`ClienteRepositorio` e `VendaRepositorio` herdam dele e acrescentam consultas específicas.

## Extras

- Testes automatizados **JUnit 5** das principais regras (`src/test`).
- **Maven** para build e dependências.

## Uso de IA

> Declaração exigida pelo enunciado. **Ajustem para refletir exatamente o que o grupo fez.**

- **Ferramenta:** Claude (Anthropic).
- **Onde e para quê:** apoio na estrutura inicial do código, no diagrama de classes, nos testes, nos
  slides e no roteiro de apresentação. O grupo revisou, executou e estudou todo o material entregue.

## Equipe e contribuições

| Integrante | Responsabilidades |
|---|---|
| [Integrante 1] | `model.dominio` (Produto e subclasses, Cliente) e testes de domínio |
| [Integrante 2] | `model.desconto`, `model.estoque`, `model.servico` e `model.excecao` |
| [Integrante 3] | `model.persistencia`, `model.fabrica` e testes de serviço |
| [Integrante 4] | `controller`, `view`, `Main`, README e diagramas |

> Cada integrante deve fazer os próprios commits da sua parte (o histórico do GitHub é verificado).

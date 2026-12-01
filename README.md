# Java: estudos e exercícios

Minha prática de Java: uma série de exercícios numerados e documentados, que continua crescendo, e uma pasta com exercícios iniciais de fundamentos. Cada exercício da série principal tem enunciado, objetivo de aprendizado, requisitos e exemplo na [documentação dos exercícios](exercicios/exercicios-documentos.md).

## Estrutura

| Pasta | Conteúdo |
|---|---|
| [`exercicios/`](exercicios) | Série principal, numerada em ordem (`exercicio_01`, `exercicio_02`, ...). Projeto Maven (Java 21). |
| [`fundamentos/`](fundamentos) | Exercícios iniciais de sequências básicas e condições. |

## Temas praticados

POO (classes, herança, polimorfismo, interfaces, classes internas), tratamento de exceções, Strings e expressões regulares, coleções (List, Set, Map, Queue), Iterator, `equals` e `hashCode`, Comparator, Generics, complexidade (Big O), Streams, Collectors e Optional.

## Como executar

- **`exercicios/`**: abra a pasta como projeto Maven na IDE (JDK 21) e execute a classe com `main` do exercício desejado.
- **`fundamentos/`**: abra a pasta na IDE. As classes estão no pacote `br.com.savio.fundamentos`.

## Projetos maiores

- [catalogo-api](https://github.com/SavioSrg/catalogo-api): API REST com Spring Boot, JPA, PostgreSQL e Flyway.
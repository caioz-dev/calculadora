# Calculadora

Projeto Java simples que implementa uma calculadora com as quatro operações aritméticas básicas, construído com Maven e testado com JUnit 5.

## Estrutura do projeto

```
calculadora/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── calculadora/
    │               └── Calculadora.java
    └── test/
        └── java/
            └── com/
                └── calculadora/
                    └── CalculadoraTest.java
```

## Operações disponíveis

| Método | Descrição |
|---|---|
| `somar(double a, double b)` | Retorna `a + b` |
| `subtrair(double a, double b)` | Retorna `a - b` |
| `multiplicar(double a, double b)` | Retorna `a * b` |
| `dividir(double a, double b)` | Retorna `a / b`; lança `IllegalArgumentException` se `b == 0` |

## Pré-requisitos

- Java 17 ou superior
- Maven 3.6 ou superior

## Como compilar

```bash
mvn compile
```

## Como rodar os testes

```bash
mvn test
```

## Como gerar o JAR

```bash
mvn package
```

O artefato gerado ficará em `target/calculadora-1.0-SNAPSHOT.jar`.

## Tecnologias

- Java 17
- JUnit Jupiter 5.10.0
- Maven Surefire Plugin 3.2.2

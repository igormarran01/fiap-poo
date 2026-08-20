# DriftProject

Projeto da faculdade (POO) simulando carros de drift.

## Classe Carro

Atributos: modelo, ano, cor e nivelCombustivel (começa em 0, o carro sempre nasce sem combustível).

O carro é criado assim:
```java
Carro carro1 = new Carro("Dodge Charger R/T", 1970, "Preto");
```

## Métodos

**abastecer(litros)** — adiciona combustível no tanque. Não deixa abastecer com valor negativo ou zero.

**andar(litros)** — gasta combustível do tanque. Não deixa andar se não tiver combustível suficiente.

```java
carro1.abastecer(50);
carro1.andar(20);
carro1.andar(100);    // erro: não tem combustível suficiente
carro1.abastecer(-10); // erro: valor inválido
```

## Rodar

A classe principal é a `SistemaPrincipal`, dentro de `src/br/com/driftproject/main`.
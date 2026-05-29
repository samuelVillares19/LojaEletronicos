# Projeto Loja de Eletrônicos

Projeto em Java para simular uma loja com 5 produtos:

- Televisão
- Rádio
- Videogame
- Tablet
- Celular

O sistema permite que o usuário escolha produtos, informe quantidades, finalize a compra e veja o resumo com subtotal e preço final.

## Conceitos usados

- Orientação a Objetos
- Herança
- Polimorfismo
- Classe abstrata
- Atributos e métodos `final`
- Vetor do tipo `Produto`
- Tratamento de entradas inválidas

## Como compilar

Abra o terminal dentro da pasta do projeto e execute:

```bash
javac src/*.java -d bin
```

## Como executar

Depois de compilar, execute:

```bash
java -cp bin Loja
```

## Estrutura

```text
LojaEletronicos/
├── README.md
└── src/
    ├── Produto.java
    ├── Televisao.java
    ├── Radio.java
    ├── Videogame.java
    ├── Tablet.java
    ├── Celular.java
    └── Loja.java
```

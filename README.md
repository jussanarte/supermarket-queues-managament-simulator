# Gestão de Filas de Supermercado — Simulador

Aplicação de consola em **Java** que simula a gestão de filas de atendimento de um supermercado. Foi desenvolvida no âmbito da disciplina de **Programação 3** do **ISPTEC**, no trabalho prático "Codar no Prolongado".

## Autor

| Nome | Número de estudante |
|---|---|
| Jussana Paim | 20230132 |

## Funcionalidades

- **Modo Manual** — o utilizador controla passo a passo a simulação.
- **Modo Automático** — o programa executa a simulação em sequência até o utilizador indicar o fim.
- **Persistência** — os dados da simulação são guardados em ficheiro e recuperados na execução seguinte.

### Modo Manual

No início, o utilizador define o número de caixas (por omissão 4) e o tempo de atendimento por produto (por omissão 5 segundos). O menu permite:

| Opção | Descrição |
|---|---|
| Mostrar filas das caixas | Mostra as caixas, as respetivas filas e as estatísticas de atendimento |
| Criar cliente | Gera um cliente com 2 a 120 produtos e coloca-o na fila da caixa com menos clientes |
| Adicionar caixa | Adiciona uma nova caixa de atendimento com fila vazia |
| Retirar caixa de atendimento | Remove as caixas que não tenham clientes em fila |
| Atender T tempo | Atende T segundos em todas as caixas, atualizando contadores e tempos |

### Modo Automático

No início, o utilizador define o número de caixas, o tempo de atendimento por produto e o intervalo máximo entre clientes (por omissão 15 segundos). Em sequência, até o utilizador terminar:

1. Mostra as filas das caixas;
2. Gera um número aleatório X entre 1 e o intervalo máximo entre clientes;
3. Cria um cliente;
4. Atende X tempo.

### Persistência

- No **arranque**, o programa verifica se existe uma simulação anterior (`dados.txt`) e pergunta se o utilizador deseja continuá-la;
- Ao **terminar**, guarda todo o estado da simulação em `dados.txt` (caixas, filas, contadores e tempos), permitindo que duas execuções não impliquem perda de informação.

## Requisitos

- JDK **14 ou superior** (o código usa *switch expressions*);
- NetBeans (recomendado) ou apenas o JDK para compilar pela linha de comandos.

## Como executar

### NetBeans (recomendado)

1. Abrir o projeto no NetBeans;
2. Executar com **F6** (Run Project).

### Linha de comandos

```sh
javac -encoding UTF-8 -d out src/main/Main.java src/entities/Cliente.java src/entities/Caixa.java src/entities/Simulacao.java src/services/ModoManual.java src/services/ModoAutomatico.java src/services/Persistencia.java src/services/EscreverNoArquivo.java
java -cp out main.Main
```

## Estrutura do projeto

```
src/
├── main/      → ponto de entrada da aplicação (Main)
├── entities/  → modelo de domínio: Cliente, Caixa, Simulacao
└── services/  → lógica de funcionamento: ModoManual, ModoAutomatico, Persistencia, EscreverNoArquivo
docs/          → enunciado do trabalho (PDF e texto)
```

## Parâmetros da simulação

| Parâmetro | Valor por omissão | Intervalo aceite |
|---|---|---|
| Número de caixas | 4 | valores positivos |
| Tempo de atendimento por produto | 5 segundos | valores positivos |
| Intervalo máximo entre clientes (modo automático) | 15 segundos | valores positivos |
| Produtos no carrinho de um cliente | — | 2 a 120 (aleatório) |

## Estado do projeto

Projeto completo face aos requisitos do enunciado: Modo Manual, Modo Automático e persistência de dados implementados e testados.

# Supermarket Queue Management — Simulator

A console application in **Java** that simulates queue management at supermarket checkouts. It was developed for the **Programming 3** course at **ISPTEC**, as the practical work "Codar no Prolongado".

## Author

| Name | Student number |
|---|---|
| Jussana Paim | 20230132 |

## Features

- **Manual Mode** — the user controls the simulation step by step.
- **Automatic Mode** — the program runs the simulation in sequence until the user stops it.
- **Persistence** — simulation data is saved to a file and restored on the next run.

### Manual Mode

At the start, the user sets the number of checkouts (default 4) and the service time per product (default 5 seconds). The menu offers:

| Option | Description |
|---|---|
| Show checkout queues | Displays the checkouts, their queues and service statistics |
| Create customer | Generates a customer with 2 to 120 products and places them in the queue of the checkout with the fewest customers |
| Add checkout | Adds a new checkout with an empty queue |
| Remove checkout | Removes checkouts that have no customers in queue |
| Serve for T time | Serves T seconds on every checkout, updating counters and times |

### Automatic Mode

At the start, the user sets the number of checkouts, the service time per product and the maximum interval between customers (default 15 seconds). It runs the following sequence until the user stops it:

1. Shows the checkout queues;
2. Generates a random number X between 1 and the maximum interval between customers;
3. Creates a customer;
4. Serves X time.

### Persistence

- At **startup**, the program checks for a previous simulation (`dados.txt`) and asks whether the user wants to continue it;
- At **shutdown**, it saves the whole simulation state to `dados.txt` (checkouts, queues, counters and times), so that two runs do not imply loss of information.

## Requirements

- JDK **14 or higher** (the code uses *switch expressions*);
- NetBeans (recommended) or just the JDK to compile from the command line.

## How to run

### NetBeans (recommended)

1. Open the project in NetBeans;
2. Run with **F6** (Run Project).

### Command line

```sh
javac -encoding UTF-8 -d out src/main/Main.java src/entities/Cliente.java src/entities/Caixa.java src/entities/Simulacao.java src/services/ModoManual.java src/services/ModoAutomatico.java src/services/Persistencia.java src/services/EscreverNoArquivo.java
java -cp out main.Main
```

## Project structure

```
src/
├── main/      → application entry point (Main)
├── entities/  → domain model: Cliente, Caixa, Simulacao
└── services/  → behaviour: ModoManual, ModoAutomatico, Persistencia, EscreverNoArquivo
docs/          → assignment statement (PDF and text)
```

## Simulation parameters

| Parameter | Default value | Accepted range |
|---|---|---|
| Number of checkouts | 4 | positive values |
| Service time per product | 5 seconds | positive values |
| Maximum interval between customers (automatic mode) | 15 seconds | positive values |
| Items in a customer's cart | — | 2 to 120 (random) |

## Project status

Complete against the assignment requirements: Manual Mode, Automatic Mode and data persistence are implemented and tested.

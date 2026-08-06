/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;
import entities.*;
import java.util.Scanner;
/**
 * Modo de funcionamento automatico da simulacao.
 * Executa em sequencia, ate o utilizador indicar fim:
 *  - Mostra as filas das caixas;
 *  - Gera um numero aleatorio X entre 1 e o intervalo maximo entre clientes;
 *  - Cria um cliente;
 *  - Atende X tempo.
 *
 * @author juuhl
 */
public class ModoAutomatico {
    public Simulacao executar(Simulacao s, Scanner read) {

        if (s == null) {
            System.out.println("--------------------------------------------");
            System.out.println("INICIALIZANDO MODO AUTOMATICO");
            System.out.println("--------------------------------------------");
            System.out.print("Digite o numero de caixas (por padrao sao 4): ");
            int numcaixas = read.nextInt();
            System.out.print("Digite o tempo de atendimento por produto (por padrao sao 5s): ");
            int tempoPorProduto = read.nextInt();
            System.out.print("Digite o intervalo maximo entre clientes (por padrao sao 15s): ");
            int intervaloMaximo = read.nextInt();

            if (tempoPorProduto <= 0 || numcaixas <= 0 || intervaloMaximo <= 0) {
                System.out.println("Gerando Simulacao padrao...");
                s = new Simulacao();
            } else {
                s = new Simulacao(numcaixas, tempoPorProduto, intervaloMaximo);
            }
        }

        int opcao;
        do {
            System.out.println("================================");
            System.out.println("SIMULACAO AUTOMATICA");
            System.out.println("================================");
            System.out.println(s);

            int X = (int) (Math.random() * s.getIntervaloMaximoEntreClientes()) + 1;
            System.out.println("Intervalo de tempo gerado: " + X + " segundos.");

            s.criarCliente();
            System.out.println("Novo Cliente Adicionado!");

            s.atenderT_Tempo(X);
            System.out.println("Atendidos " + X + " segundo(s).");

            System.out.print("\nDeseja continuar a simulacao? (1 - Sim, 0 - Terminar): ");
            opcao = read.nextInt();
        } while (opcao != 0);

        System.out.println("\nTerminando Modo Automatico...\n");
        return s;
    }
}

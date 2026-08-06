/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
import entities.*;
import services.*;
import java.util.Scanner;
/**
 * @author juuhl
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int opcao;
        Simulacao simulacao = null;
        
        //Le a informacao do suporte de dados no inicio da execucao
        if(Persistencia.existeSimulacaoGuardada()){
            System.out.print("Foi encontrada uma simulacao anterior. Deseja continua-la? (1 - Sim, 0 - Nova): ");
            int continuar = read.nextInt();
            if(continuar == 1){
                try{
                    simulacao = Persistencia.carregar();
                    System.out.println("Simulacao anterior carregada com sucesso.\n");
                }catch(Exception e){
                    System.err.println("Nao foi possivel carregar a simulacao anterior. Iniciando uma nova.\n");
                    simulacao = null;
                }
            }
        }
        
        do{
            System.out.println("\n--------------------------------------------");
            System.out.println("GESTAO DE FILAS DE SUPERMERCADO - SIMULADOR");
            System.out.println("--------------------------------------------");
            System.out.println("1. Modo Manual");
            System.out.println("2. Modo Automatico");
            System.out.println("0. Terminar Simulacao");
            System.out.println("--------------------------------------------");
            System.out.print("Digite a opcao desejada: ");
            opcao = read.nextInt();
            
            switch(opcao){
                case 0 -> {
                    //Salvaguarda os dados quando o programa termina
                    if(simulacao != null){
                        try{
                            Persistencia.gravar(simulacao);
                            System.out.println("\nDados guardados com sucesso.");
                        }catch(Exception e){
                            System.err.println("\nNao foi possivel guardar os dados.");
                        }
                    }
                    System.out.println("\nEncerrando Simulacao...");
                }
                case 1 -> {
                    ModoManual m = new ModoManual();
                    simulacao = m.executar(simulacao, read);
                }
                case 2 -> {
                    ModoAutomatico m = new ModoAutomatico();
                    simulacao = m.executar(simulacao, read);
                }
                default -> System.out.println("Opcao Invalida! Tente novamente.");
            }
        }while(opcao != 0);
    }
}

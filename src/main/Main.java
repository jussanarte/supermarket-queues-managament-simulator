/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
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
                    System.out.println("\nEncerrando Simulacao...");
                    System.exit(0);
                }
                case 1 -> {
                    ModoManual m = new ModoManual();
                    m.executar();
                }
                case 2 -> {
                }
                default -> System.out.println("Opcao Invalida! Tente novamente.");
            }
        }while(opcao != 0);
       
        
        
        
    }
    
}

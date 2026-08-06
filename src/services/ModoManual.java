/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;
import entities.*;
import java.util.Scanner;
/**
 *
 * @author juuhl
 */
public class ModoManual {
    public Simulacao executar(Simulacao s, Scanner read){
      int opcao;
      
      if (s == null) {
          System.out.println("--------------------------------------------");
          System.out.println("INICIALIZANDO MODO MANUAL");
          System.out.println("--------------------------------------------");
          System.out.print("Digite o numero de caixas (por padrao sao 4): ");
          int numcaixas = read.nextInt();
          System.out.print("Digite o tempo de atendimento por produto (por padrao sao 5s): ");
          int tempoPorProduto = read.nextInt();
          
          if(tempoPorProduto <= 0 || numcaixas <= 0){
              System.out.println("Gerando Simulacao padrao...");
              s = new Simulacao();
          }else{
              s = new Simulacao(numcaixas, tempoPorProduto);
          }
      }
     
      do{
          System.out.println("================================");
          System.out.println("1. Mostrar fila de Caixas");
          System.out.println("2. Criar Cliente");
          System.out.println("3. Adicionar Caixa");
          System.out.println("4. Retirar Caixa de Atendimento");
          System.out.println("5. Atender T tempo");
          System.out.println("0. Terminar Modo Manual");
          System.out.println("=================================");
          System.out.print("Digite a opcao desejada: ");
          opcao = read.nextInt();
          
          switch(opcao){
              case 0 -> {
                  System.out.println("\nTerminando Modo Manual...\n");
                  EscreverNoArquivo e = new EscreverNoArquivo();
                  e.executar("RelatorioModoManual.txt", s.toString());
              
              }
              case 1 -> {
                  System.out.println(s);
                  System.out.println("");
              }
              case 2 -> {
                  s.criarCliente();
                  System.out.println("\nNovo Cliente Adicionado!\n");
              }
              case 3 -> {
                  s.adicionarCaixa();
                  System.out.println("\nNovo Caixa Adicionado!\n");
              }
              case 4 -> {
                  System.out.println("\nCaixas Atuais: " + s.getNumeroCaixas());
                  s.retirarCaixa();
                  System.out.println("Caixa(s) Removido(s)!");
                  System.out.println("Caixas Restantes: " + s.getNumeroCaixas() + "\n");
              }
              case 5 -> {
                  System.out.print("Digite o tempo de atendimento: ");
                  int T = read.nextInt();
                  if(T > 0){
                      s.atenderT_Tempo(T);
                  }else{
                      System.out.println("\nTempo nao pode ser negativo!");
                  }
              }
              default -> System.out.println("Opcao Invalida! Tente novamente.");
          }
          
      }while(opcao != 0);
      
      return s;
    }
}

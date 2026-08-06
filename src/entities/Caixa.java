/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author juuhl
 */
public class Caixa {
   private static int contadorID = 1;
   private final int caixaID;
   private int numeroClientesAtendidos;
   private int tempoTotalDeAtendimentoEmSegundos;
   private int tempoMedioDeAtendimentoEmSegundos;
   private int tempoRestanteClienteTopo;
   private final Queue<Cliente> clientesNaFila = new LinkedList<>();

    public Caixa(){
        this.caixaID = contadorID++;
        this.numeroClientesAtendidos = 0;
        this.tempoMedioDeAtendimentoEmSegundos = 0;
        this.tempoTotalDeAtendimentoEmSegundos = 0;
        this.tempoRestanteClienteTopo = 0;
    }

    //Construtor de restauro (usado ao carregar dados de simulacoes anteriores)
    public Caixa(int caixaID, int numeroClientesAtendidos, int tempoTotalDeAtendimentoEmSegundos, int tempoRestanteClienteTopo){
        this.caixaID = caixaID;
        this.numeroClientesAtendidos = numeroClientesAtendidos;
        this.tempoTotalDeAtendimentoEmSegundos = tempoTotalDeAtendimentoEmSegundos;
        this.tempoRestanteClienteTopo = tempoRestanteClienteTopo;
        atualizarTempoMedio();
    }
    
    public static void setContadorID(int valor) {
        contadorID = valor;
    }
 
    //GETTERS
    public int getCaixaID() {
        return caixaID;
    }
    
    public int getNumeroClientesNaFila() {
        return clientesNaFila.size();
    }

    public int getNumeroClientesAtendidos() {
        return numeroClientesAtendidos;
    }

    public int getTempoTotalDeAtendimentoEmSegundos() {
        return tempoTotalDeAtendimentoEmSegundos;
    }

    public int getTempoMedioDeAtendimentoEmSegundos() {
        return tempoMedioDeAtendimentoEmSegundos;
    }

    public int getTempoRestanteClienteTopo() {
        return tempoRestanteClienteTopo;
    }

    public Queue<Cliente> getClientesNaFila() {
        return clientesNaFila;
    }

    public void setTempoRestanteClienteTopo(int tempoRestanteClienteTopo) {
        this.tempoRestanteClienteTopo = tempoRestanteClienteTopo;
    }
     
    public void atualizarTempoMedio(){
       if (numeroClientesAtendidos > 0) {
            this.tempoMedioDeAtendimentoEmSegundos = this.tempoTotalDeAtendimentoEmSegundos/this.numeroClientesAtendidos;
        } else {
           this.tempoMedioDeAtendimentoEmSegundos = 0;
        }
    }
    
    public void adicionarClienteNaFila(Cliente cliente){
        clientesNaFila.add(cliente);
    }
    
    public void atenderCliente(int T){
        //Validacao: T tem de ser positivo
       if(T <= 0){
           return;
       }
       //Loop que processa até T = 0 Ou fila vazia
       while(T > 0 && !clientesNaFila.isEmpty()){
           Cliente atual = clientesNaFila.peek();
           
           if(atual == null){
               this.tempoRestanteClienteTopo = 0;
               return;
           }
           //Caso 1: T < Tempo Restante
           int tempoRestante = this.tempoRestanteClienteTopo;
           if(T < tempoRestante){
               this.tempoRestanteClienteTopo -= T;
               this.tempoTotalDeAtendimentoEmSegundos += T;
               T = 0; //Todo o tempo foi consumido.
           } else{ 
               clientesNaFila.poll();
               this.numeroClientesAtendidos++;
               this.tempoTotalDeAtendimentoEmSegundos += tempoRestante;
               T -= tempoRestante;
               
               if(clientesNaFila.peek() != null){
                   this.tempoRestanteClienteTopo = clientesNaFila.peek().getTempoTotalAtendimento();
               }else{
                   this.tempoRestanteClienteTopo = 0;
                   T = 0;
               }
           } 
            atualizarTempoMedio();
       }    
    }
   
    //OVERRIDES
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nCaixa: ").append(caixaID);
        sb.append("\nClientes Atendidos: ").append(numeroClientesAtendidos);
        sb.append("\nTempo Total de Atendimento: ").append(tempoTotalDeAtendimentoEmSegundos).append(" segundos.");
        sb.append("\nTempo Medio de Atendimento: ").append(tempoMedioDeAtendimentoEmSegundos).append(" segundos.");
        sb.append("\nTempo Restante para Atender Cliente no Topo: ").append(tempoRestanteClienteTopo).append(" segundos.");
        sb.append("\nClientes na Fila: ").append(clientesNaFila.size()).append("\n");
        
        int i = 0;
        
        for(Cliente c: clientesNaFila){
            sb.append(c.toString());
           
            if(i < clientesNaFila.size()- 1){
                sb.append(" <- ");
            }
            i++;
        }
        return sb.toString();
    }
}

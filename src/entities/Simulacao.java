/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;
import java.util.ArrayList;

/**
 *
 * @author juuhl
 */
public class Simulacao {
   private int numeroCaixas;
   private int tempoDeAtendimentoPorProdutoEmSegundos;
   private int intervaloMaximoEntreClientes;
   private final ArrayList<Caixa> caixas;

    //Para Simulacao Padrao
    public Simulacao(){
       this.caixas = new ArrayList<>();
       this.numeroCaixas = 4;
       this.tempoDeAtendimentoPorProdutoEmSegundos = 5;
       this.intervaloMaximoEntreClientes = 15;
       
       for(int i = 0; i < numeroCaixas; i++){
           caixas.add(new Caixa());
       }
    }
    //Para Simulacao Padronizada no Modo Manual
    public Simulacao(int numeroCaixas, int tempoDeAtendimentoPorProdutoEmSegundos) {
        this.caixas = new ArrayList<>();
        this.tempoDeAtendimentoPorProdutoEmSegundos = tempoDeAtendimentoPorProdutoEmSegundos;
        this.intervaloMaximoEntreClientes =  15;
        this.numeroCaixas = numeroCaixas;
        for(int i = 0; i < this.numeroCaixas; i++){
           caixas.add(new Caixa());
        }
    }
    //Para Simulacao Padronizada no Modo Automatico
    public Simulacao(int numeroCaixas, int tempoDeAtendimentoPorProdutoEmSegundos, int intervaloMaximoEntreClientes) {
        this.caixas = new ArrayList<>();
        this.tempoDeAtendimentoPorProdutoEmSegundos = tempoDeAtendimentoPorProdutoEmSegundos;
        this.intervaloMaximoEntreClientes = intervaloMaximoEntreClientes;
        this.numeroCaixas = numeroCaixas;
        for(int i = 0; i < this.numeroCaixas; i++){
           caixas.add(new Caixa());
        }
    }
    //Construtor de restauro (usado ao carregar dados de simulacoes anteriores)
    public Simulacao(ArrayList<Caixa> caixasRestauradas, int tempoDeAtendimentoPorProdutoEmSegundos, int intervaloMaximoEntreClientes) {
        this.caixas = new ArrayList<>(caixasRestauradas);
        this.numeroCaixas = this.caixas.size();
        this.tempoDeAtendimentoPorProdutoEmSegundos = tempoDeAtendimentoPorProdutoEmSegundos;
        this.intervaloMaximoEntreClientes = intervaloMaximoEntreClientes;
    }

    //GETTERS
    public int getTempoDeAtendimentoPorProdutoEmSegundos() {
        return tempoDeAtendimentoPorProdutoEmSegundos;
    }

    public int getNumeroCaixas() {
        return numeroCaixas;
    }

    public int getIntervaloMaximoEntreClientes() {
        return intervaloMaximoEntreClientes;
    }
    
    public ArrayList<Caixa> getCaixas() {
        return caixas;
    }
    
    public void adicionarCaixa(){
        this.caixas.add(new Caixa());
        this.numeroCaixas = caixas.size();
    }
    
    public void retirarCaixa(){
       caixas.removeIf(c -> c.getNumeroClientesNaFila() == 0);
       this.numeroCaixas = caixas.size();
    }
    
    public void criarCliente(){
       Cliente novoC = new Cliente(tempoDeAtendimentoPorProdutoEmSegundos);
       Caixa menorFila = null;
       int menorNumeroClientes = Integer.MAX_VALUE; //comeca com o maior valor possivel
       for(Caixa c : caixas){
           int clientesNaFila = c.getNumeroClientesNaFila();
           
           if(clientesNaFila < menorNumeroClientes){
               menorNumeroClientes = clientesNaFila;
               menorFila = c;
           }
       }
       if(menorFila != null){
           menorFila.adicionarClienteNaFila(novoC);
           if(menorNumeroClientes == 0){
               menorFila.setTempoRestanteClienteTopo((int) novoC.getTempoTotalAtendimento());
           }
       }
    }
    
    public void atenderT_Tempo(int T){
        if(!caixas.isEmpty()){
            for(Caixa c : caixas){
             c.atenderCliente(T);
            } 
        }
        
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Numero de Caixas: ").append(numeroCaixas);
        sb.append("\nTempo de Atendimento por Produto: ").append(tempoDeAtendimentoPorProdutoEmSegundos).append(" segundos.");
        sb.append("\nIntervalo Maximo entre Clientes: ").append(intervaloMaximoEntreClientes).append(" segundos.");
        sb.append("\nCaixas: ");
        sb.append("\n----------------------------");
        int i = 0;
        
        for(Caixa c: caixas){
            sb.append(c.toString());
            if(i < caixas.size() - 1){
               sb.append("\n----------------------------");
            }
            i++;
        }
        return sb.toString();
    }
    
    
    
    

}

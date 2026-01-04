/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author juuhl
 */
public class Cliente {
    private static int contadorID = 1;
    private final int idCliente;
    private final int produtosNoCarrinho;
    private int tempoTotalAtendimento;
    
    public Cliente(int tempoPorProdutos) {
        this.idCliente = contadorID++;
        produtosNoCarrinho = (int) Math.floor(Math.random() * (120 - 2 + 1) + 2);
        tempoTotalAtendimento = produtosNoCarrinho * tempoPorProdutos; 
    }
    
    //GETTERS
    public int getIdCliente() {
        return idCliente;
    }

    public int getProdutosNoCarrinho() {
        return produtosNoCarrinho;
    }
    
    public int getTempoTotalAtendimento() {
        return tempoTotalAtendimento;
    }
    
    @Override
    public String toString() {
        return String.format("Cliente %03d (%d produtos)", idCliente, produtosNoCarrinho);
    }  
}

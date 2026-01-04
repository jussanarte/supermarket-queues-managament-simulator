/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;
import java.io.FileWriter;
import java.io.IOException;
/**
 *
 * @author juuhl
 */
public class EscreverNoArquivo {
    public void executar(String nomeFicheiro, String conteudo){
       
       try(FileWriter escrita = new FileWriter(nomeFicheiro)){
           escrita.write(conteudo);
           
           System.out.printf("Ficheiro \'%s\' gravado com sucesso", nomeFicheiro);
       }catch(IOException e){
           System.err.printf("Nao foi possivel gravar o ficheiro \'%s\'", nomeFicheiro);
       }
    }
}

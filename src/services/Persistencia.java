/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;
import entities.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
/**
 * Responsavel pela persistencia dos dados da simulacao em ficheiro.
 * Garante que duas execucoes do programa nao impliquem perda de informacao.
 *
 * @author juuhl
 */
public class Persistencia {
    private static final String FICHEIRO = "dados.txt";

    private Persistencia() {
    }

    public static boolean existeSimulacaoGuardada() {
        return new File(FICHEIRO).exists();
    }

    public static void gravar(Simulacao s) throws IOException {
        try (PrintWriter escrita = new PrintWriter(new FileWriter(FICHEIRO))) {
            escrita.println("TEMPO_POR_PRODUTO;" + s.getTempoDeAtendimentoPorProdutoEmSegundos());
            escrita.println("INTERVALO_MAXIMO;" + s.getIntervaloMaximoEntreClientes());

            for (Caixa c : s.getCaixas()) {
                escrita.println("CAIXA;" + c.getCaixaID() + ";" + c.getNumeroClientesAtendidos()
                        + ";" + c.getTempoTotalDeAtendimentoEmSegundos() + ";" + c.getTempoRestanteClienteTopo());
                for (Cliente cl : c.getClientesNaFila()) {
                    escrita.println("CLIENTE;" + cl.getIdCliente() + ";" + cl.getProdutosNoCarrinho()
                            + ";" + cl.getTempoTotalAtendimento());
                }
            }
        }
    }

    public static Simulacao carregar() throws IOException {
        ArrayList<Caixa> caixas = new ArrayList<>();
        int tempoPorProduto = 5;
        int intervaloMaximo = 15;
        int maxCaixaId = 0;
        int maxClienteId = 0;
        Caixa caixaAtual = null;

        try (Scanner leitura = new Scanner(new File(FICHEIRO))) {
            while (leitura.hasNextLine()) {
                String linha = leitura.nextLine().trim();
                if (linha.isEmpty()) {
                    continue;
                }

                String[] campos = linha.split(";");
                switch (campos[0]) {
                    case "TEMPO_POR_PRODUTO" -> tempoPorProduto = Integer.parseInt(campos[1]);
                    case "INTERVALO_MAXIMO" -> intervaloMaximo = Integer.parseInt(campos[1]);
                    case "CAIXA" -> {
                        caixaAtual = new Caixa(
                                Integer.parseInt(campos[1]),
                                Integer.parseInt(campos[2]),
                                Integer.parseInt(campos[3]),
                                Integer.parseInt(campos[4]));
                        caixas.add(caixaAtual);
                        maxCaixaId = Math.max(maxCaixaId, Integer.parseInt(campos[1]));
                    }
                    case "CLIENTE" -> {
                        if (caixaAtual != null) {
                            Cliente cl = new Cliente(
                                    Integer.parseInt(campos[1]),
                                    Integer.parseInt(campos[2]),
                                    Integer.parseInt(campos[3]));
                            caixaAtual.adicionarClienteNaFila(cl);
                            maxClienteId = Math.max(maxClienteId, Integer.parseInt(campos[1]));
                        }
                    }
                }
            }
        }

        Caixa.setContadorID(maxCaixaId + 1);
        Cliente.setContadorID(maxClienteId + 1);

        return new Simulacao(caixas, tempoPorProduto, intervaloMaximo);
    }
}

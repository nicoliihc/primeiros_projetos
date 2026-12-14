package org.example;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.*;


public class Main {
    static void main(String[] args) {
        String caminhoArquivo = "C://Users//61020959878//Downloads//ativos.csv/";
        File arquivo = new File(caminhoArquivo);
        if(arquivo.exists()){
            System.out.println("O arquivo existe. Iniciado a leitura...");
            try(BufferedReader arquivoBuffer = new BufferedReader(new FileReader(arquivo))){
                String linha;
                while((linha = arquivoBuffer.readLine())!= null){
                    String[] dados = linha.split(",");
                    String host = dados[0];
                    String sistema = dados[2];
                    if (sistema.equalsIgnoreCase("Linux")) {
                        System.out.println("Host com Linux: " + host);
                    }
                }
                arquivoBuffer.close();
            }catch(IOException erro){
                System.out.println("Erro na leitura do arquivo"+erro.getMessage());
            }
        }else{
            System.out.println("O arquivo não existe.");
        }
    }
}



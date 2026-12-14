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
                int registros = 0;
                while((linha = arquivoBuffer.readLine())!= null){
                    registros++;
                }
                System.out.println("Total de registros: " + (registros-1));
                arquivoBuffer.close();
            }catch(IOException erro){
                System.out.println("Erro na leitura do arquivo"+erro.getMessage());
            }
        }else{
            System.out.println("O arquivo não existe.");
        }
    }
}


package org.example;
import java.io.*;


public class Main {
    static void main(String[] args) {
        String caminhoArquivo = "C://Users//61020959878//Downloads//ativos.csv/";
        File arquivo = new File(caminhoArquivo);
        if (arquivo.exists()) {
            System.out.println("O arquivo existe. Iniciado a leitura...");
            try (BufferedReader arquivoBuffer = new BufferedReader(new FileReader(arquivo))) {
                String linha;
                int maquinas = 0;
                int linux = 0;
                int windows = 0;
                int firewall = 0;
                int Switch = 0;
                int router = 0;
                int impressora = 0;
                int camera = 0;
                int iot = 0;
                int storage = 0;


                while ((linha = arquivoBuffer.readLine()) != null) {
                    maquinas++;
                    String[] dados = linha.split(",");
                    String sistema = dados[2];
                    if (sistema.equalsIgnoreCase("Linux")) {
                        linux++;
                    }
                    if (sistema.equalsIgnoreCase("Windows")) {
                        windows++;
                    }
                    if (sistema.equalsIgnoreCase("Firewall")) {
                        firewall++;
                    }
                    if (sistema.equalsIgnoreCase("Switch")) {
                        Switch++;
                    }
                    if (sistema.equalsIgnoreCase("Router")) {
                        router++;
                    }
                    if (sistema.equalsIgnoreCase("Impressora")) {
                        impressora++;
                    }
                    if (sistema.equalsIgnoreCase("Camera")) {
                        camera++;
                    }
                    if (sistema.equalsIgnoreCase("IOT")) {
                        iot++;
                    }
                    if (sistema.equalsIgnoreCase("Storage")) {
                        storage++;
                    }
                }
                System.out.println("Sistemas com Linux: " + linux);
                System.out.println("Sistemas com Windows: " + windows);
                System.out.println("Sistemas com Firewall: " + firewall);
                System.out.println("Sistemas com Switch: " + Switch);
                System.out.println("Sistemas com Router: " + router);
                System.out.println("Sistemas com Impressora: " + impressora);
                System.out.println("Sistemas com Camera: " + camera);
                System.out.println("Sistemas com IOT: " + iot);
                System.out.println("Sistemas com Storage: " + storage);
                System.out.println("Total de Sistemas: " + (maquinas - 1));


                arquivoBuffer.close();
            } catch (IOException erro) {
                System.out.println("Erro na leitura do arquivo" + erro.getMessage());
            }
        } else {
            System.out.println("O arquivo não existe.");
        }
    }
}
package org.example;
import java.io.*;

public class Main {
    static void main() {
        try {
            BufferedReader leitor = new BufferedReader(new FileReader("C:/Users/61020959878/Downloads/ativos.csv"));
            BufferedWriter escritor = new BufferedWriter(new FileWriter("C:/Users/61020959878/Desktop/relatorio.csv"));

            String linha = leitor.readLine();
            escritor.write(linha + ", CRITICIDADE, STATUS");
            escritor.newLine();
            int windows = 0;
            int linux = 0;
            int macos = 0;

            while((linha = leitor.readLine()) != null ){
                String [] dados = linha.split(",");
                String host = dados[0];
                String ip = dados[1];
                String so = dados[2];

                String status;
                String criticidade;

                if(so.contains("Linux")){
                    criticidade = "Alta";
                    linux++;
                } else {
                    criticidade = "Baixa";
                }

                if(so.contains("Linux")){
                    status = ", Em Monitoramento";
                }
                else if (so.contains("Windows")){
                    status = ", Online";
                    windows++;
                }else{
                    status = "";
                }

                if(so.contains("MacOS")){
                    macos++;
                }

                escritor.write(host + ", " +
                        ip + ", " +
                        so + ", " +
                        criticidade +
                        status);
                escritor.newLine();
            }
            leitor.close();
            escritor.close();

            System.out.println("O Relatório foi Gerado com Sucesso!!");
            System.out.println("Quantidade de Host's com Linux: " + linux);
            System.out.println("Quantidade de Host's com Windows: " + windows);
            System.out.println("Quantidade de Host's com MacOS: " + macos);

        } catch (IOException e) {
            System.out.println("Erro: "+ e.getMessage());
        }
    }
}

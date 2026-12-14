package org.example;
import java.time.LocalDate;
import java.io.*;

public class Main {
    static void main() {
        LocalDate data = LocalDate.now();
        try {
            BufferedReader leitor = new BufferedReader(new FileReader("C:/Users/61020959878/Downloads/ativos.csv"));
            BufferedWriter escritor = new BufferedWriter(new FileWriter("C:/Users/61020959878/Desktop/relatorio.csv"));

            String linha = leitor.readLine();
            escritor.write(linha + ", CRITICIDADE, STATUS, DATA_AUDITORIA");
            escritor.newLine();

            while((linha = leitor.readLine()) != null ){
                String [] dados = linha.split(",");
                String host = dados[0];
                String ip = dados[1];
                String so = dados[2];

                String status;
                String criticidade;

                if(so.contains("Linux")){
                    criticidade = "Alta";
                } else {
                    criticidade = "Baixa";
                }

                if(so.contains("Linux")){
                    status = ", Em Monitoramento";
                }
                else if (so.contains("Windows")){
                    status = ", Online";
                }else{
                    status = "";
                }

                escritor.write(host + ", " +
                        ip + ", " +
                        so + ", " +
                        criticidade +
                        status + ", " + data);
                escritor.newLine();
            }
            leitor.close();
            escritor.close();

            System.out.println("O Relatório foi Gerado com Sucesso!!");




        } catch (IOException e) {
            System.out.println("Erro: "+ e.getMessage());
        }
    }
}

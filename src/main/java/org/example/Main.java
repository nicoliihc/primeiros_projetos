package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        verificarPar();
    }

    public static void verificarPar() {
        Scanner entrada = new Scanner(System.in);
        boolean resposta;

        System.out.println("Digite um número inteiro:  ");
        int numero = entrada.nextInt();


        if (numero % 2 == 0){
            resposta = true;
            System.out.println(resposta);
        }else{
            resposta = false;
            System.out.println(resposta);
        }
    }
}

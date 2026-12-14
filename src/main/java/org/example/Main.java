package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);

        System.out.println("\nInsira um valor inteiro para o Parâmetro 1: ");
        int c = entrada.nextInt();

        System.out.println("Insira um valor inteiro para o Parâmetro 2: ");
        int d = entrada.nextInt();

        System.out.println("Insira um valor inteiro para o Parâmetro 3: ");
        int e = entrada.nextInt();

        System.out.println("\nO maior número entre os parâmetros é: " + maiorNumero(c, d, e));
    }

    public static int maiorNumero(int c, int d, int e) {
        int maiorNumero = 0;

        if (c > maiorNumero){
            maiorNumero = c;
        }

        if (d > maiorNumero) {
            maiorNumero = d;
        }

        if (e > maiorNumero){
            maiorNumero = e;
        }

        return maiorNumero;
    }
}
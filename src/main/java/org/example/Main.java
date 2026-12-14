package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        calcularMedia();
    }

    public static void calcularMedia() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("\nInforme a primeira nota: ");
        double n1 = entrada.nextDouble();


        System.out.println("Informe a segunda nota: ");
        double n2 = entrada.nextDouble();


        System.out.println("Informe a terceira nota: ");
        double n3 = entrada.nextDouble();


        System.out.println("A média das notas é: " + ((n1 + n2 + n3)/3) );
    }
}

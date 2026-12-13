package org.example.desafio04;

import java.util.Scanner;

public class TabuadaParOuImpar {

    static void main() {

        Scanner teclado = new Scanner(System.in);

        while (true) {

            System.out.print("Digite um número da Tabuada: ");
            int numero = teclado.nextInt();

            System.out.println("===== TABUADA É PAR OU IMPAR =====");

            for (int i = 1; i <= 10; i++) {
                int resultado = numero * i;
                System.out.println(numero + " x " + i + " = " + resultado);

                if (resultado % 2 == 0) {
                    System.out.println("É par");
                } else {
                    System.out.println("É impar");
                }
            }

            teclado.close();

        }

    }
}

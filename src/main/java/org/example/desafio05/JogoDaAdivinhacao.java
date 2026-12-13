package org.example.desafio05;

import java.util.Random;
import java.util.Scanner;

public class JogoDaAdivinhacao {

    static void main() {

        Scanner teclado = new Scanner(System.in);

        int numero = 1;

        Random random = new Random();

        int numeroSecreto = random.nextInt(100);

        do {
            System.out.print("Digite um número: ");
            int valor = teclado.nextInt();

            if (valor > numeroSecreto) {
                System.out.println("O número secreto é menor!");
            } else if (valor < numeroSecreto) {
                System.out.println("O número secreto é maior!");
            } else {
                System.out.println("Parabéns! Você acertou!");
            }

            System.out.print("Quer jogar de novo? ");
            boolean jogarDeNovo = teclado.nextBoolean();
            teclado.close();

        } while (numero <= 100);



    }
}

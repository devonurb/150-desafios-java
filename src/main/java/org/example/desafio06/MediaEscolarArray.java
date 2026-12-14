package org.example.desafio06;

import java.util.Locale;
import java.util.Scanner;

public class MediaEscolarArray {

    static void main() {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Quantos alunos existem na turma? ");
        int quantidade = teclado.nextInt();

        if (quantidade <= 0) {
            System.out.println("A quantidade de alunos deve ser maior do que zero.");
            teclado.close();
            return;
        }

        double[] notas = new double[quantidade];

        double soma = 0;
        double maiorNota = 0;
        double menorNota = 0;

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a nota do aluno " + (i + 1) + ": ");
            double nota = teclado.nextDouble();

            while (nota < 0 || nota > 10) {
                System.out.print("Nota inválida! Digite entre 0 e 10: ");
                nota = teclado.nextDouble();
            }

            notas[i] = nota;

            soma += nota;

            if (nota > maiorNota) {
                maiorNota = nota;
            }

            if (nota < menorNota) {
                menorNota = nota;
            }

        }

        double media = soma / quantidade;

        int aprovados = 0;
        int recuperacao = 0;
        int reprovados = 0;

        System.out.println("\n===== RESULTADO DA TURMA =====");

        for (int i = 0; i < notas.length; i++){
            if (notas[i] >= 7) {
                aprovados++;
            } else if (notas[i] >= 5) {
                recuperacao++;
            } else {
                reprovados++;
            }
        }

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > media) {
                System.out.println("Aluno " + (i + 1) + ": " + notas[i]);
            }
        }

        double somaQuadrados = 0;

        for (int i = 0; i < notas.length; i++) {
            double diferenca = notas[i] - media;

            somaQuadrados += Math.pow(diferenca, 2);
        }

        double variancia = somaQuadrados / quantidade;

        double desvioPadrao = Math.sqrt(variancia);

        System.out.println("\n===== ESTATISTICAS =====");

        System.out.printf("Media da turma: %.2f%n", media);

        System.out.printf("Maior nota: %.2f%n", maiorNota);

        System.out.printf("Menor nota: %.2f%n", menorNota);

        System.out.println("Aprovados: "+ aprovados);
        System.out.println("Recuperação: "+ recuperacao);
        System.out.println("Reprovados: "+ reprovados);

        System.out.printf("Desvio Padrão: %.2f%n", desvioPadrao);
    }
}

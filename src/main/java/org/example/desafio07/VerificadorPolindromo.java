package org.example.desafio07;

import java.text.Normalizer;
import java.util.Scanner;

public class VerificadorPolindromo {

    // 1. Normaliza o texto: minúsculas, sem acentos, sem espaços nem pontuação
    public static String normalizarTexto(String texto) {
        if (texto == null) {
            return "";
        }
        String semAcentos = Normalizer.normalize(texto.toLowerCase(), Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        // Mantém apenas letras e números
        return semAcentos.replaceAll("[^a-z0-9]", "");
    }

    // 2. Verificação usando laço (dois ponteiros: início e fim)
    public static boolean ehPalindromoComLaco(String texto) {
        String limpa = normalizarTexto(texto);

        if (limpa.isEmpty()) {
            return false;
        }

        int esquerda = 0;
        int direita = limpa.length() - 1;

        while (esquerda < direita) {
            if (limpa.charAt(esquerda) != limpa.charAt(direita)) {
                return false;
            }

            esquerda++;
            direita--;
        }

        return true;
    }

    // 3. Verificação usando StringBuilder.reverse()
    public static boolean ehPalindromoComStringBuilder(String texto) {
        String limpa = normalizarTexto(texto);
        if (limpa.isEmpty()) {
            return false;
        }

        String invertida = new StringBuilder(limpa).reverse().toString();
        return limpa.equals(invertida);
    }

    // 4. Desafio extra: maior trecho palíndromo dentro de uma frase (no texto normalizado)
    public static String maiorTrechoPalindromo(String frase) {
        String limpa = normalizarTexto(frase);
        if (limpa.isEmpty()) {
            return "";
        }

        String maior = "";

        for (int i = 0; i < limpa.length(); i++) {
            for (int j = i + 1; j <= limpa.length(); j++) {
                String sub = limpa.substring(i, j);
                if (sub.length() > maior.length() && ehPalindromoComStringBuilder(sub)) {
                    maior = sub;
                }
            }
        }

        return maior;
    }

    static void main() {

        String[] testes = {
                "arara",
                "radar"
        };

        for (String teste : testes) {
            System.out.println("Original: " + teste);
            System.out.println("  Com laço:          " + ehPalindromoComLaco(teste));
            System.out.println("  Com StringBuilder: " + ehPalindromoComStringBuilder(teste));
        }

        String fraseExtra = "Hoje vi um radar e uma arara no jardim!";
        System.out.println("\nFrase do desafio extra: " + fraseExtra);
        System.out.println("Maior trecho palíndromo: " + maiorTrechoPalindromo(fraseExtra));
    }
}

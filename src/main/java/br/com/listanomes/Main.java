package br.com.listanomes;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class Main {

    public static void main(String[] args) {

        // -------------------------------------------------------
        // 1. LISTA DE NOMES
        // -------------------------------------------------------
        List<String> nomes = Arrays.asList(
                "Ana",
                "Bruno",
                "Carlos",
                "Amanda",
                "Beatriz",
                "Antônio",
                "Diego",
                "Aline",
                "Fernanda",
                "Augusto"
        );

        // -------------------------------------------------------
        // 2. INSTANCIANDO A INTERFACE FUNCIONAL COM LAMBDA
        // -------------------------------------------------------
        FiltroNome filtroPorA = nome -> nome.startsWith("A");

        // -------------------------------------------------------
        // 3. APLICANDO O FILTRO COM STREAM + LAMBDA
        // -------------------------------------------------------
        List<String> nomesFiltrados = nomes.stream()
                .filter(nome -> filtroPorA.testar(nome)) // usa nossa interface funcional
                .collect(Collectors.toList());

        // -------------------------------------------------------
        // 4. EXIBINDO OS RESULTADOS
        // -------------------------------------------------------
        System.out.println("===========================================");
        System.out.println("  Lista de Nomes Filtrados com Lambda");
        System.out.println("===========================================");
        System.out.println("Todos os nomes: " + nomes);
        System.out.println();
        System.out.println("Nomes que começam com 'A':");

        nomesFiltrados.forEach(nome -> System.out.println("  -> " + nome));

        System.out.println();
        System.out.println("Total encontrado: " + nomesFiltrados.size() + " nome(s).");
        System.out.println("===========================================");

        // -------------------------------------------------------
        // BÔNUS: usando o método de referência (method reference)
        // como alternativa ao lambda nome -> filtroPorA.testar(nome)
        // -------------------------------------------------------
        System.out.println();
        System.out.println("--- Bônus: usando Method Reference ---");

        nomes.stream()
                .filter(filtroPorA::testar) // equivalente ao lambda acima
                .forEach(nome -> System.out.println("  -> " + nome));
    }
}

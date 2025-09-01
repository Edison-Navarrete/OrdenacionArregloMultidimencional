/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ordenacionarreglomultidimecional;

/**
 *
 * @author Edison Navarrete
 */
public class OrdenacionArregloMultidimecional {

    // 2. Escribe un programa que incluya una matriz bidimensional con valores 
    //numéricos (puede ser una matriz pequeña de 3x3).

    public static void main(String[] args) {
        // Definimos la matriz bidimensional con valores numéricos
        int[][] matriz = {
            {5, 2, 8},
            {1, 9, 4},
            {7, 3, 6}
        };

        // 4. Muestra la matriz original
        System.out.println("Matriz Original:");
        imprimirMatriz(matriz);

        // Especificamos qué fila queremos ordenar (por ejemplo, la segunda 
        //fila, que es el índice 1)
        int indiceFilaAOrdenar = 1;

        // 3. Implementa una función que ordene una fila específica de la 
        //matriz en orden ascendente utilizando un algoritmo de ordenación de tu 
        //elección (por ejemplo, Bubble Sort o QuickSort).
        ordenarFila(matriz, indiceFilaAOrdenar);

        // 4. Muestra la matriz con la fila ordenada.
        System.out.println("\nMatriz con la fila " + indiceFilaAOrdenar + " ordenada:");
        imprimirMatriz(matriz);
    }

    /**
     * Ordena una fila específica de la matriz en orden ascendente usando Bubble Sort.
     * @param matriz La matriz a modificar.
     * @param indiceFila El índice de la fila que se desea ordenar.
     */
    public static void ordenarFila(int[][] matriz, int indiceFila) {
        // Verificamos que el índice de la fila sea válido
        if (indiceFila >= 0 && indiceFila < matriz.length) {
            int[] fila = matriz[indiceFila];
            int n = fila.length;

            // Algoritmo de ordenación Bubble Sort
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - 1 - i; j++) {
                    // Intercambia si el elemento encontrado es mayor que el siguiente elemento
                    if (fila[j] > fila[j + 1]) {
                        int temp = fila[j];
                        fila[j] = fila[j + 1];
                        fila[j + 1] = temp;
                    }
                }
            }
            // La matriz se modifica directamente al ordenar la fila
        } else {
            System.out.println("Error: Índice de fila no válido.");
        }
    }

    /**
     * Método auxiliar para imprimir la matriz.
     * @param matriz La matriz a imprimir.
     */
    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t"); // Usamos \t para tabulación y mejor alineación
            }
            System.out.println(); // Salto de línea al final de cada fila
        }
    }
}
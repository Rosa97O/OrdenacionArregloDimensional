/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ordenacionarreglodimensional;

/**
 *
 * @author matia
 */
public class OrdenacionArregloDimensional {

        // Función para imprimir la matriz
    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Función para ordenar una fila usando Bubble Sort
    public static void ordenarFila(int[][] matriz, int fila) {
        int n = matriz[fila].length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (matriz[fila][j] > matriz[fila][j + 1]) {
                    // Intercambiar
                    int temp = matriz[fila][j];
                    matriz[fila][j] = matriz[fila][j + 1];
                    matriz[fila][j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        // Declaramos una matriz de ejemplo
        int[][] matriz = {
            {5, 2, 9},
            {8, 1, 6},
            {7, 3, 4}
        };

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        // Ordenamos la segunda fila (índice 1)
        ordenarFila(matriz, 1);

        System.out.println("\nMatriz con la segunda fila ordenada:");
        imprimirMatriz(matriz);
    }
}
   

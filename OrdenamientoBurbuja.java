package com.itsx.aed.unidad5;

import java.util.Arrays;

/**
 * Clase que implementa el algoritmo de ordenamiento por Burbuja (Bubble Sort).
 * Materia: AED-1026 Estructura de Datos
 * Unidad 5
 */
public class OrdenamientoBurbuja {

    public static void main(String[] args) {
        // 1. Declaración de un arreglo desordenado
        int[] arreglo = {64, 34, 25, 12, 22, 11, 90, 45, 3, 78};

        System.out.println("=== ALGORITMO DE ORDENAMIENTO POR BURBUJA ===");
        System.out.println("\nArreglo ORIGINAL (desordenado):");
        imprimirArreglo(arreglo);

        // 2. Llamada al método que ordena el arreglo
        ordenarBurbuja(arreglo);

        System.out.println("\nArreglo ORDENADO:");
        imprimirArreglo(arreglo);
    }

    /**
     * Método que realiza el ordenamiento por burbuja.
     * Compara elementos adyacentes y los intercambia si están en el orden incorrecto.
     * @param arr Arreglo de enteros a ordenar.
     */
    public static void ordenarBurbuja(int[] arr) {
        int n = arr.length;
        boolean intercambio;

        // Ciclo externo: controla el número de pasadas
        for (int i = 0; i < n - 1; i++) {
            intercambio = false;
            
            // Ciclo interno: compara e intercambia elementos adyacentes
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Intercambio de valores (swap)
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    intercambio = true;
                }
            }
            // Optimización: Si no hubo intercambios en esta pasada, el arreglo ya está ordenado
            if (!intercambio) {
                break;
            }
        }
    }

    /**
     * Método auxiliar para imprimir el arreglo en consola.
     * @param arr Arreglo a imprimir.
     */
    public static void imprimirArreglo(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }
}
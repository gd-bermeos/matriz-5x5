package com.mycompany.debersemana11;

import java.util.Scanner;

public class TAREAS11 {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            int[][] matriz = new int[5][5];
            
            // Ingreso de datos
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    System.out.print("Ingrese valor para [" + i + "][" + j + "]: ");
                    matriz[i][j] = sc.nextInt();
                }
            }
            
            // Mostrar matriz
            System.out.println("\nMatriz ingresada:");
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    System.out.print(matriz[i][j] + "\t");
                }
                System.out.println();
            }
        }
    }
}
    

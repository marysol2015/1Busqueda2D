/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa1_busqueda2d;

/**
 *
 * @author SONIA
 */
public class Programa1_Busqueda2D {

  public static void main(String[] args) {
        
        int[][] m = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int b = 9;

        int[] p = busValor(m, b);

        if (p[0] != -1) {
            System.out.println("El valor " + b + " se encontro");
            System.out.println("Su posicion es: [" + p[0] + ", " + p[1] + "]");
        } else {
            System.out.println("El valor " + b + " no se encontró en la matriz.");
        }
    }

    public static int[] busValor(int[][] m, int b) {
           for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (m[i][j] == b) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
  }

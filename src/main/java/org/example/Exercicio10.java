/**
 * exercicio 11) Array e loop
 *
 * Declare um array
 * de inteiros, por exemplo int[] numeros = {3, 5, 7, 9, 11}. Use um loop (for ou for-each)
 * para percorrer o array e exibir cada elemento no console
 */
package org.example;

public class Exercicio10 {
    public static void main(String[] args) {

        int[] numeros = {3, 5, 7, 9, 11};

        for (int i = 0; i < numeros.length; i++){
            System.out.println(numeros[i]);
        }
    }
}

/**
 * Declare duas variáveis inteiras x e y.
 * <p>
 * a. Se x for maior que y, imprima “x é maior que y”.
 * <p>
 * b. Se x for igual a y, imprima “x é igual a y”.
 * <p>
 * c. Caso contrário, imprima “x é menor que y”.
 */
package org.example;

public class Exercicio06 {
    public static void main(String[] args) {
        int x, y;

        x = 1;
        y = 5;

        if (x > y) {
            System.out.println("x é maior que y");
        } else if (x == y) {
            System.out.println("x é igual a y");
        } else {
            System.out.println("x é menor que y");
        }
    }
}

/**
 * Peça que façam um programa que receba
 * (ou declare) dois números inteiros x e y e calcule +, –, ×, ÷ (divisão inteira)
 * e resto (módulo). Exiba cada resultado numa linha separada.
 */
package org.example;

public class Exercicio05 {
    public static void main(String[] args) {

        int x, y;

        x = 10;
        y = 2;

        System.out.println("A soma de " + x + " e " + y + " é = " + (x + y));
        System.out.println("A subtração de "  + x + " e " + y + " é = " + (x - y));
        System.out.println("A multiplicação de "  + x + " e " + y + " é = " + (x * y));
        System.out.println("A divisão de "  + x + " e " + y + " é = " + (x / y));
        System.out.println("O módulo de "  + x + " e " + y + " é =  " + (x % y));
    }
}

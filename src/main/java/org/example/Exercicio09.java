/**
 * Exercicio 10) Trabalhando com Strings
 * <p>
 * Leia (ou declare)
 * uma String, por exemplo "Olá Mundo", e depois imprima o comprimento da string (length()),
 * e a mesma string em letra maiúscula (toUpperCase()).
 */
package org.example;

public class Exercicio09 {
    public static void main(String[] args) {

        String coisa = "Olá mundo!";

        System.out.println(coisa + " tem " + coisa.length() + " caracteres. ");
        System.out.println(coisa.toUpperCase());
    }
}

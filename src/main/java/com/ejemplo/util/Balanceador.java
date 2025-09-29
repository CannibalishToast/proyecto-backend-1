package com.ejemplo.util;

import com.ejemplo.model.Pila;

public class Balanceador {

    public static boolean estaBalanceada(String expresion) {
        // Usamos pila génerica pero el ejemplo requiere que sea de caracteres
        Pila<Character> pila = new Pila<>();

        for (char c : expresion.toCharArray()) {
            // Si es un carácter de apertura, lo metemos en la pila
            if (c == '(' || c == '{' || c == '[') {
                pila.push(c);
            }
            // Si es de cierre, comprobamos que haya uno correspondiente en la cima
            else if (c == ')' || c == '}' || c == ']') {
                if (pila.isEmpty()) {
                    return false; // hay un cierre sin apertura previa
                }

                char tope = pila.pop();
                if (!coinciden(tope, c)) {
                    return false; // apertura y cierre no coinciden
                }
            }
            // cualquier otro carácter se ignora
        }

        // Al final la pila debe estar vacía si todo se cerró bien
        return pila.isEmpty();
    }

    // metodo auxiliar para comprobar correspondencia
    private static boolean coinciden(char apertura, char cierre) {
        return (apertura == '(' && cierre == ')') ||
               (apertura == '{' && cierre == '}') ||
               (apertura == '[' && cierre == ']');
    }
}

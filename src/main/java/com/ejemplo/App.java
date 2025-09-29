package com.ejemplo;

import com.ejemplo.util.Balanceador;

public class App {
    public static void main(String[] args) {
        String expresion1 = "(a+b)+(c+a)";
        String expresion2 = "(a+b+(c+a)";

        System.out.println(expresion1 + " ¿balanceada? " + Balanceador.estaBalanceada(expresion1));
        System.out.println(expresion2 + " ¿balanceada? " + Balanceador.estaBalanceada(expresion2));
    }
}

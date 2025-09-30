package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class VerificadorBalanceo {

    // Verifica si una expresión tiene los paréntesis/llaves/corchetes balanceados
    public static boolean isBalanced(String expr) {
        Pila<Character> pila = new Pila<>();

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            // Si es un carácter de apertura, lo apilamos
            if (c == '(' || c == '[' || c == '{') {
                pila.push(c);              // <-- uso de la instancia 'pila'
            } else if (c == ')' || c == ']' || c == '}') {
                // Si hay cierre sin apertura correspondiente -> no balanceado
                if (pila.isEmpty()) return false;

                char top = pila.pop();     // <-- uso de la instancia 'pila'
                if (!matches(top, c)) return false;
            }
            // Ignoramos otros caracteres
        }

        // Si al final hay elementos en la pila -> paréntesis sin cerrar
        return pila.isEmpty();
    }

    // Comprueba si apertura y cierre coinciden
    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')')
                || (open == '[' && close == ']')
                || (open == '{' && close == '}');
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Verificador de balanceo de paréntesis (escribe 'exit' para salir).");
        while (true) {
            System.out.print("\nIngresa una expresión: ");
            String line = br.readLine();
            if (line == null) break;
            line = line.trim();
            if (line.equalsIgnoreCase("exit")) {
                System.out.println("Saliendo...");
                break;
            }
            boolean balanced = isBalanced(line);
            if (balanced) {
                System.out.println("La expresión está bien balanceada.");
            } else {
                System.out.println("La expresión está mal balanceada.");
            }
        }
    }
}
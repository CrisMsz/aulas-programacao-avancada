/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apoio;

/**
 *
 * @author Home
 */
public class ValidadorCPF {

    public static boolean isValido(String cpf) {
        if (cpf == null) {
            return false;
        }

        String numeros = cpf.replaceAll("\\D", "");

        if (numeros.length() != 11 || numeros.matches("(\\d)\\1{10}")) {
            return false;
        }

        try {
            int soma = 0;
            for (int i = 0; i < 9; i++) {
                soma += (numeros.charAt(i) - '0') * (10 - i);
            }
            int primeiroDigito = 11 - (soma % 11);
            if (primeiroDigito >= 10) {
                primeiroDigito = 0;
            }
            if (primeiroDigito != (numeros.charAt(9) - '0')) {
                return false;
            }

            soma = 0;
            for (int i = 0; i < 10; i++) {
                soma += (numeros.charAt(i) - '0') * (11 - i);
            }
            int segundoDigito = 11 - (soma % 11);
            if (segundoDigito >= 10) {
                segundoDigito = 0;
            }

            return segundoDigito == (numeros.charAt(10) - '0');
        } catch (Exception e) {
            return false;
        }
    }
}

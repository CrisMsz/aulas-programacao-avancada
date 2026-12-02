/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apoio;

import java.awt.Component;
import javax.swing.JOptionPane;

public class Mensagem {

    public static void info(Component parent, String texto) {
        JOptionPane.showMessageDialog(parent, texto, "Informação", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void aviso(Component parent, String texto) {
        JOptionPane.showMessageDialog(parent, texto, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    public static void erro(Component parent, String texto) {
        JOptionPane.showMessageDialog(parent, texto, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirmar(Component parent, String texto) {
        int opcao = JOptionPane.showConfirmDialog(
                parent, texto, "Confirmação", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE
        );
        return opcao == JOptionPane.YES_OPTION;
    }
}

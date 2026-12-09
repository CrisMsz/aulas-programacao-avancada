/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import entidades.Jogo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Home
 */
public class ControlaJogoTest {

    private final ControlaJogo controlaJogo = new ControlaJogo();

    @Test
    @DisplayName("Entrada inválida: deve lançar exceção ao salvar jogo nulo")
    void deveRecusarJogoNulo() {
        assertThrows(IllegalArgumentException.class, () -> controlaJogo.salvar(null));
    }

    @Test
    @DisplayName("Borda: deve lançar exceção quando valor da diária for zero")
    void deveRecusarValorDiariaZero() {
        Jogo jogo = new Jogo(null, 1, "God of War", "Ação", 0.0);
        assertThrows(IllegalArgumentException.class, () -> controlaJogo.salvar(jogo));
    }

    @Test
    @DisplayName("Entrada inválida: deve lançar exceção quando valor da diária for negativo")
    void deveRecusarValorDiariaNegativo() {
        Jogo jogo = new Jogo(null, 1, "God of War", "Ação", -15.0);
        assertThrows(IllegalArgumentException.class, () -> controlaJogo.salvar(jogo));
    }

    @Test
    @DisplayName("Entrada inválida: deve lançar exceção quando título estiver vazio")
    void deveRecusarTituloVazio() {
        Jogo jogo = new Jogo(null, 1, "   ", "Ação", 10.0);
        assertThrows(IllegalArgumentException.class, () -> controlaJogo.salvar(jogo));
    }

    @Test
    @DisplayName("Borda: deve lançar exceção ao excluir com ID zero ou negativo")
    void deveRecusarExcluirIdInvalido() {
        assertThrows(IllegalArgumentException.class, () -> controlaJogo.excluir(0));
        assertThrows(IllegalArgumentException.class, () -> controlaJogo.excluir(-1));
    }

}

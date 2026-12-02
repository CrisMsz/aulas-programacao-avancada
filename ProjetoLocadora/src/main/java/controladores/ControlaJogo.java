/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import daos.JogoDAO;
import daos.JogoDAOjdbc;
import entidades.Jogo;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Home
 */
public class ControlaJogo {

    private final JogoDAO jogoDAO = new JogoDAOjdbc();

    public void salvar(Jogo jogo) throws SQLException {
        if (jogo == null) {
            throw new IllegalArgumentException("Jogo inválido.");
        }
        if (jogo.getIdPlataforma() == null || jogo.getIdPlataforma() <= 0) {
            throw new IllegalArgumentException("Selecione uma plataforma válida.");
        }
        if (jogo.getTitulo() == null || jogo.getTitulo().trim().isEmpty()) {
            throw new IllegalArgumentException("O título do jogo é obrigatório.");
        }
        if (jogo.getGenero() == null || jogo.getGenero().trim().isEmpty()) {
            throw new IllegalArgumentException("O gênero do jogo é obrigatório.");
        }
        if (jogo.getValorDiaria() <= 0) {
            throw new IllegalArgumentException("O valor da diária deve ser maior que zero.");
        }

        jogoDAO.salvar(jogo);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Selecione um jogo válido para excluir.");
        }
        jogoDAO.excluir(id);
    }

    public List<Jogo> listar() throws SQLException {
        return jogoDAO.listar();
    }
}

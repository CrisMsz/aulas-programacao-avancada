/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import daos.ExemplarDAO;
import daos.ExemplarDAOjdbc;
import entidades.Exemplar;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Home
 */
public class ControlaExemplar {

    private final ExemplarDAO exemplarDAO = new ExemplarDAOjdbc();

    public void salvar(Exemplar exemplar) throws SQLException {
        if (exemplar == null) {
            throw new IllegalArgumentException("Exemplar inválido.");
        }
        if (exemplar.getIdJogo() == null || exemplar.getIdJogo() <= 0) {
            throw new IllegalArgumentException("Selecione um jogo válido.");
        }
        if (exemplar.getCodigoSerie() == null || exemplar.getCodigoSerie().trim().isEmpty()) {
            throw new IllegalArgumentException("O código de série do exemplar é obrigatório.");
        }

        exemplarDAO.salvar(exemplar);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Selecione um exemplar válido para excluir.");
        }
        exemplarDAO.excluir(id);
    }

    public List<Exemplar> listar() throws SQLException {
        return exemplarDAO.listar();
    }
}

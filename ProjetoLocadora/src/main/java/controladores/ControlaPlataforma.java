/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import daos.PlataformaDAO;
import daos.PlataformaDAOjdbc;
import entidades.Plataforma;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Home
 */
public class ControlaPlataforma {

    private final PlataformaDAO plataformaDAO = new PlataformaDAOjdbc();

    public void salvar(Plataforma plataforma) throws SQLException {
        if (plataforma == null) {
            throw new IllegalArgumentException("Plataforma inválida.");
        }
        if (plataforma.getNome() == null || plataforma.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da plataforma é obrigatório.");
        }

        plataformaDAO.salvar(plataforma);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Selecione uma plataforma válida para excluir.");
        }
        plataformaDAO.excluir(id);
    }

    public List<Plataforma> listar() throws SQLException {
        return plataformaDAO.listar();
    }
}

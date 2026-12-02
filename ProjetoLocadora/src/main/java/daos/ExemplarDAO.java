/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import entidades.Exemplar;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Home
 */
public interface ExemplarDAO {

    void salvar(Exemplar exemplar) throws SQLException;

    void excluir(int id) throws SQLException;

    List<Exemplar> listar() throws SQLException;
}

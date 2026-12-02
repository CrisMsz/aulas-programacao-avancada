/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import entidades.Exemplar;
import entidades.Locacao;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Home
 */
public interface LocacaoDAO {

    List<Exemplar> listarExemplaresDisponiveis() throws SQLException;

    boolean salvarLocacaoTransacional(Locacao locacao) throws SQLException;
}

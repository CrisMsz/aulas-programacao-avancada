/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import entidades.Plataforma;
import java.sql.SQLException;
import java.util.List;

public interface PlataformaDAO {

    void salvar(Plataforma plataforma) throws SQLException;

    void excluir(int id) throws SQLException;

    List<Plataforma> listar() throws SQLException;
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import entidades.Cliente;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Home
 */
public interface ClienteDAO {

    void salvar(Cliente cliente) throws SQLException;

    void excluir(int id) throws SQLException;

    List<Cliente> listar() throws SQLException;

    List<Cliente> buscarPorIdOuCpf(String termo) throws SQLException;
}

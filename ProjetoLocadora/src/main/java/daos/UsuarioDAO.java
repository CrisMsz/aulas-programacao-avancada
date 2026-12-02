/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import entidades.Usuario;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Home
 */
public interface UsuarioDAO {

    void salvar(Usuario usuario) throws SQLException;

    void excluir(int id) throws SQLException;

    List<Usuario> listar() throws SQLException;

    Usuario autenticar(String login, String senha) throws SQLException;
}

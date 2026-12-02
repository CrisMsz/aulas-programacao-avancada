/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import daos.UsuarioDAO;
import daos.UsuarioDAOjdbc;
import entidades.Usuario;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Home
 */
public class ControlaUsuario {

    private final UsuarioDAO usuarioDAO = new UsuarioDAOjdbc();

    public void salvar(Usuario usuario) throws SQLException {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário inválido.");
        }
        if (usuario.getNome() == null || usuario.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do usuário é obrigatório.");
        }
        if (usuario.getLogin() == null || usuario.getLogin().trim().isEmpty()) {
            throw new IllegalArgumentException("O login é obrigatório.");
        }
        if (usuario.getSenha() == null || usuario.getSenha().trim().isEmpty()) {
            throw new IllegalArgumentException("A senha é obrigatória.");
        }

        usuarioDAO.salvar(usuario);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Selecione um usuário válido para excluir.");
        }
        usuarioDAO.excluir(id);
    }

    public List<Usuario> listar() throws SQLException {
        return usuarioDAO.listar();
    }

    public Usuario autenticar(String login, String senha) throws SQLException {
        if (login == null || login.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe login e senha.");
        }
        return usuarioDAO.autenticar(login.trim(), senha);
    }
}

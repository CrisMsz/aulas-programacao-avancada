/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import apoio.ValidadorCPF;
import daos.ClienteDAO;
import daos.ClienteDAOjdbc;
import entidades.Cliente;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Home
 */
public class ControlaCliente {

    private final ClienteDAO clienteDAO = new ClienteDAOjdbc();

    public void salvar(Cliente cliente) throws SQLException {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inválido.");
        }
        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do cliente é obrigatório.");
        }
        if (!ValidadorCPF.isValido(cliente.getCpf())) {
            throw new IllegalArgumentException("CPF inválido! Verifique a numeração digitada.");
        }

        clienteDAO.salvar(cliente);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("Selecione um cliente válido para excluir.");
        }
        clienteDAO.excluir(id);
    }

    public List<Cliente> listar() throws SQLException {
        return clienteDAO.listar();
    }

    public List<Cliente> buscarPorIdOuCpf(String termo) throws SQLException {
        if (termo == null || termo.trim().isEmpty()) {
            return clienteDAO.listar();
        }
        return clienteDAO.buscarPorIdOuCpf(termo.trim());
    }
}

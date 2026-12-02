/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import banco.ConexaoBD;
import entidades.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Home
 */
public class ClienteDAOjdbc implements ClienteDAO {

    @Override
    public void salvar(Cliente cliente) throws SQLException {
        if (cliente.getId() == null) {
            String sql = "INSERT INTO clientes (nome, cpf, telefone, email) VALUES (?, ?, ?, ?)";
            try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, cliente.getNome());
                ps.setString(2, cliente.getCpf());
                ps.setString(3, cliente.getTelefone());
                ps.setString(4, cliente.getEmail());
                ps.executeUpdate();
            }
        } else {
            String sql = "UPDATE clientes SET nome = ?, cpf = ?, telefone = ?, email = ? WHERE id = ?";
            try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, cliente.getNome());
                ps.setString(2, cliente.getCpf());
                ps.setString(3, cliente.getTelefone());
                ps.setString(4, cliente.getEmail());
                ps.setInt(5, cliente.getId());
                ps.executeUpdate();
            }
        }
    }

    @Override
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM clientes WHERE id = ?";
        try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Cliente> listar() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id, nome, cpf, telefone, email FROM clientes ORDER BY id";

        try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Cliente(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("telefone"),
                        rs.getString("email")
                ));
            }
        }
        return lista;
    }

    @Override
    public List<Cliente> buscarPorIdOuCpf(String termo) throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        boolean ehNumero = termo.matches("\\d+");
        String sql = ehNumero
                ? "SELECT id, nome, cpf, telefone, email FROM clientes WHERE id = ? OR cpf LIKE ? ORDER BY id"
                : "SELECT id, nome, cpf, telefone, email FROM clientes WHERE cpf LIKE ? ORDER BY id";

        try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            if (ehNumero) {
                ps.setInt(1, Integer.parseInt(termo));
                ps.setString(2, "%" + termo + "%");
            } else {
                ps.setString(1, "%" + termo + "%");
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Cliente(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getString("telefone"),
                            rs.getString("email")
                    ));
                }
            }
        }
        return lista;
    }
}

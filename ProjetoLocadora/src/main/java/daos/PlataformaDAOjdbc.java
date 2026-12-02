/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import banco.ConexaoBD;
import entidades.Plataforma;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlataformaDAOjdbc implements PlataformaDAO {

    @Override
    public void salvar(Plataforma plataforma) throws SQLException {
        if (plataforma.getId() == null) {
            String sql = "INSERT INTO plataformas (nome) VALUES (?)";
            try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, plataforma.getNome());
                ps.executeUpdate();
            }
        } else {
            String sql = "UPDATE plataformas SET nome = ? WHERE id = ?";
            try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, plataforma.getNome());
                ps.setInt(2, plataforma.getId());
                ps.executeUpdate();
            }
        }
    }

    @Override
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM plataformas WHERE id = ?";
        try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Plataforma> listar() throws SQLException {
        List<Plataforma> lista = new ArrayList<>();
        String sql = "SELECT id, nome FROM plataformas ORDER BY nome";

        try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Plataforma(
                        rs.getInt("id"),
                        rs.getString("nome")
                ));
            }
        }
        return lista;
    }
}

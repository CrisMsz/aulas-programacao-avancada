/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import banco.ConexaoBD;
import entidades.Exemplar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Home
 */
public class ExemplarDAOjdbc implements ExemplarDAO {

    @Override
    public void salvar(Exemplar exemplar) throws SQLException {
        if (exemplar.getId() == null) {
            String sql = "INSERT INTO exemplares (id_jogo, codigo_serie, status_conservacao, disponivel) VALUES (?, ?, ?, ?)";
            try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, exemplar.getIdJogo());
                ps.setString(2, exemplar.getCodigoSerie());
                ps.setString(3, exemplar.getStatusConservacao());
                ps.setBoolean(4, exemplar.isDisponivel());
                ps.executeUpdate();
            }
        } else {
            String sql = "UPDATE exemplares SET id_jogo = ?, codigo_serie = ?, status_conservacao = ?, disponivel = ? WHERE id = ?";
            try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, exemplar.getIdJogo());
                ps.setString(2, exemplar.getCodigoSerie());
                ps.setString(3, exemplar.getStatusConservacao());
                ps.setBoolean(4, exemplar.isDisponivel());
                ps.setInt(5, exemplar.getId());
                ps.executeUpdate();
            }
        }
    }

    @Override
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM exemplares WHERE id = ?";
        try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Exemplar> listar() throws SQLException {
        List<Exemplar> lista = new ArrayList<>();
        String sql = "SELECT id, id_jogo, codigo_serie, status_conservacao, disponivel FROM exemplares ORDER BY id";

        try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Exemplar(
                        rs.getInt("id"),
                        rs.getInt("id_jogo"),
                        rs.getString("codigo_serie"),
                        rs.getString("status_conservacao"),
                        rs.getBoolean("disponivel")
                ));
            }
        }
        return lista;
    }
}

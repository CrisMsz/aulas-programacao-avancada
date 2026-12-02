/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import banco.ConexaoBD;
import entidades.Jogo;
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
public class JogoDAOjdbc implements JogoDAO {

    @Override
    public void salvar(Jogo jogo) throws SQLException {
        if (jogo.getId() == null) {
            String sql = "INSERT INTO jogos (id_plataforma, titulo, genero, valor_diaria) VALUES (?, ?, ?, ?)";
            try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, jogo.getIdPlataforma());
                ps.setString(2, jogo.getTitulo());
                ps.setString(3, jogo.getGenero());
                ps.setDouble(4, jogo.getValorDiaria());
                ps.executeUpdate();
            }
        } else {
            String sql = "UPDATE jogos SET id_plataforma = ?, titulo = ?, genero = ?, valor_diaria = ? WHERE id = ?";
            try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, jogo.getIdPlataforma());
                ps.setString(2, jogo.getTitulo());
                ps.setString(3, jogo.getGenero());
                ps.setDouble(4, jogo.getValorDiaria());
                ps.setInt(5, jogo.getId());
                ps.executeUpdate();
            }
        }
    }

    @Override
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM jogos WHERE id = ?";
        try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Jogo> listar() throws SQLException {
        List<Jogo> lista = new ArrayList<>();
        String sql = "SELECT id, id_plataforma, titulo, genero, valor_diaria FROM jogos ORDER BY id";

        try (Connection conn = ConexaoBD.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Jogo(
                        rs.getInt("id"),
                        rs.getInt("id_plataforma"),
                        rs.getString("titulo"),
                        rs.getString("genero"),
                        rs.getDouble("valor_diaria")
                ));
            }
        }
        return lista;
    }
}

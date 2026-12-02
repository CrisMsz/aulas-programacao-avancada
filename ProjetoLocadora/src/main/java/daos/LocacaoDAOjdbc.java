/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import banco.ConexaoBD;
import entidades.Exemplar;
import entidades.ItemLocacao;
import entidades.Locacao;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Home
 */
public class LocacaoDAOjdbc implements LocacaoDAO {

    @Override
    public List<Exemplar> listarExemplaresDisponiveis() throws SQLException {
        List<Exemplar> lista = new ArrayList<>();
        String sql = "SELECT id, id_jogo, codigo_serie, status_conservacao, disponivel "
                + "FROM exemplares WHERE disponivel = true ORDER BY id";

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

    @Override
    public boolean salvarLocacaoTransacional(Locacao locacao) throws SQLException {
        String sqlLocacao = "INSERT INTO locacoes (id_cliente, data_locacao, data_prevista_devolucao) VALUES (?, ?, ?)";
        String sqlItem = "INSERT INTO itens_locacao (id_locacao, id_exemplar, valor_pago_diaria) VALUES (?, ?, ?)";
        String sqlAtualizarExemplar = "UPDATE exemplares SET disponivel = false WHERE id = ? AND disponivel = true";

        try (Connection conn = ConexaoBD.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement psLocacao = conn.prepareStatement(sqlLocacao, Statement.RETURN_GENERATED_KEYS); PreparedStatement psItem = conn.prepareStatement(sqlItem); PreparedStatement psAtualizar = conn.prepareStatement(sqlAtualizarExemplar)) {

                psLocacao.setInt(1, locacao.getIdCliente());
                psLocacao.setDate(2, Date.valueOf(locacao.getDataLocacao()));
                psLocacao.setDate(3, Date.valueOf(locacao.getDataPrevistaDevolucao()));
                psLocacao.executeUpdate();

                int idLocacaoGerado;
                try (ResultSet rs = psLocacao.getGeneratedKeys()) {
                    if (!rs.next()) {
                        conn.rollback();
                        return false;
                    }
                    idLocacaoGerado = rs.getInt(1);
                }

                for (ItemLocacao item : locacao.getItens()) {
                    psAtualizar.setInt(1, item.getIdExemplar());
                    int linhasAtualizadas = psAtualizar.executeUpdate();

                    if (linhasAtualizadas == 0) {
                        conn.rollback();
                        return false;
                    }

                    psItem.setInt(1, idLocacaoGerado);
                    psItem.setInt(2, item.getIdExemplar());
                    psItem.setDouble(3, item.getValorPagoDiaria());
                    psItem.executeUpdate();
                }

                conn.commit();
                return true;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}

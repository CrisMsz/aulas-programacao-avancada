/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import daos.JogoDAO;
import daos.JogoDAOjdbc;
import daos.LocacaoDAO;
import daos.LocacaoDAOjdbc;
import entidades.Exemplar;
import entidades.ItemLocacao;
import entidades.Jogo;
import entidades.Locacao;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * @author Home
 */
public class ControlaLocacao {

    private final LocacaoDAO locacaoDAO = new LocacaoDAOjdbc();
    private final JogoDAO jogoDAO = new JogoDAOjdbc();

    public List<Exemplar> listarExemplaresDisponiveis() throws SQLException {
        return locacaoDAO.listarExemplaresDisponiveis();
    }

    public double buscarValorDiariaDoExemplar(Exemplar exemplar) throws SQLException {
        if (exemplar == null || exemplar.getIdJogo() == null) {
            throw new IllegalArgumentException("Exemplar inválido.");
        }

        List<Jogo> jogos = jogoDAO.listar();
        for (Jogo jogo : jogos) {
            if (jogo.getId().equals(exemplar.getIdJogo())) {
                return jogo.getValorDiaria();
            }
        }
        throw new IllegalArgumentException("Jogo não encontrado para o exemplar selecionado.");
    }

    public boolean realizarLocacao(Integer idCliente, List<ItemLocacao> itens, int diasPrazo) throws SQLException {
        if (idCliente == null || idCliente <= 0) {
            throw new IllegalArgumentException("Selecione um cliente válido.");
        }
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("Adicione ao menos um exemplar ao carrinho.");
        }
        if (diasPrazo <= 0) {
            throw new IllegalArgumentException("O prazo de devolução deve ser de pelo menos 1 dia.");
        }

        Set<Integer> exemplaresUnicos = new HashSet<>();
        for (ItemLocacao item : itens) {
            if (item.getIdExemplar() == null || !exemplaresUnicos.add(item.getIdExemplar())) {
                throw new IllegalArgumentException("Há exemplares inválidos ou duplicados no carrinho.");
            }
            if (item.getValorPagoDiaria() <= 0) {
                throw new IllegalArgumentException("Todos os itens devem possuir valor de diária maior que zero.");
            }
        }

        LocalDate dataPrevista = LocalDate.now().plusDays(diasPrazo);
        Locacao locacao = new Locacao(idCliente, dataPrevista);
        locacao.setItens(new ArrayList<>(itens));

        return locacaoDAO.salvarLocacaoTransacional(locacao);
    }
}

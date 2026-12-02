/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author Home
 */
public class Exemplar {

    private Integer id;
    private Integer idJogo;
    private String codigoSerie;
    private String statusConservacao;
    private boolean disponivel;

    public Exemplar() {
    }

    public Exemplar(Integer id, Integer idJogo, String codigoSerie, String statusConservacao, boolean disponivel) {
        this.id = id;
        this.idJogo = idJogo;
        this.codigoSerie = codigoSerie;
        this.statusConservacao = statusConservacao;
        this.disponivel = disponivel;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdJogo() {
        return idJogo;
    }

    public void setIdJogo(Integer idJogo) {
        this.idJogo = idJogo;
    }

    public String getCodigoSerie() {
        return codigoSerie;
    }

    public void setCodigoSerie(String codigoSerie) {
        this.codigoSerie = codigoSerie;
    }

    public String getStatusConservacao() {
        return statusConservacao;
    }

    public void setStatusConservacao(String statusConservacao) {
        this.statusConservacao = statusConservacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "Exemplar #" + id + " - Série: " + codigoSerie;
    }

}

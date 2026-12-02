/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.time.LocalDate;

/**
 *
 * @author Home
 */
public class ItemLocacao {

    private Integer id;
    private Integer idLocacao;
    private Integer idExemplar;
    private double valorPagoDiaria;

    public ItemLocacao() {
    }

    public ItemLocacao(Integer idExemplar, double valorPagoDiaria) {
        this.idExemplar = idExemplar;
        this.valorPagoDiaria = valorPagoDiaria;
    }

    public ItemLocacao(Integer id, Integer idLocacao, Integer idExemplar, double valorPagoDiaria) {
        this.id = id;
        this.idLocacao = idLocacao;
        this.idExemplar = idExemplar;
        this.valorPagoDiaria = valorPagoDiaria;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdLocacao() {
        return idLocacao;
    }

    public void setIdLocacao(Integer idLocacao) {
        this.idLocacao = idLocacao;
    }

    public Integer getIdExemplar() {
        return idExemplar;
    }

    public void setIdExemplar(Integer idExemplar) {
        this.idExemplar = idExemplar;
    }

    public double getValorPagoDiaria() {
        return valorPagoDiaria;
    }

    public void setValorPagoDiaria(double valorPagoDiaria) {
        this.valorPagoDiaria = valorPagoDiaria;
    }

}

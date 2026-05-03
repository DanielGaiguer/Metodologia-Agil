/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.metodologia_agil.model;

/**
 *
 * @author gaigu
 */
public class EquipamentoDepartamentoDTO {
    private Integer id;
    private String codigoPatrimonio;
    private String tipo;
    private String marca;
    private String nomeDepartamento;
    private int andar;

    public EquipamentoDepartamentoDTO() {
    }

    public EquipamentoDepartamentoDTO(Integer id, String codigoPatrimonio, String tipo, String marca, String nomeDepartamento, int andar) {
        this.id = id;
        this.codigoPatrimonio = codigoPatrimonio;
        this.tipo = tipo;
        this.marca = marca;
        this.nomeDepartamento = nomeDepartamento;
        this.andar = andar;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public void setCodigoPatrimonio(String codigoPatrimonio) {
        this.codigoPatrimonio = codigoPatrimonio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getNomeDepartamento() {
        return nomeDepartamento;
    }

    public void setNomeDepartamento(String nome) {
        this.nomeDepartamento = nome;
    }

    public int getAndar() {
        return andar;
    }

    public void setAndar(int andar) {
        this.andar = andar;
    }
    
    
}

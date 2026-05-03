/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.metodologia_agil.model;


public class RelatorioDTO {
    private String departamento;
    private int totalEquipamentos;

    public RelatorioDTO() {
    }

    public RelatorioDTO(String departamento, int totalEquipamentos) {
        this.departamento = departamento;
        this.totalEquipamentos = totalEquipamentos;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public int getTotalEquipamentos() {
        return totalEquipamentos;
    }

    public void setTotalEquipamentos(int totalEquipamentos) {
        this.totalEquipamentos = totalEquipamentos;
    }
   
    
    
}

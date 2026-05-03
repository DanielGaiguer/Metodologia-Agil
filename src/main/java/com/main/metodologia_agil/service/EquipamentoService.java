/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.metodologia_agil.service;

import com.main.metodologia_agil.model.EquipamentoDTO;
import com.main.metodologia_agil.model.EquipamentoDepartamentoDTO;
import com.main.metodologia_agil.repositoy.EquipamentoDAO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EquipamentoService {
    @Autowired
    private EquipamentoDAO repository;
    
    public List<EquipamentoDepartamentoDTO> listEquipamentos() {
        return repository.listEquipamentos();
    }
    
    public String addEquipamento(EquipamentoDTO equipamento){
        if (!repository.IdDepartamentoExiste(equipamento.getIdDepartamento())){
            return "Erro, este departamento não existe";
        }
        
        return repository.addEquipamento(equipamento);
    }
    
    public String editEquipamento(EquipamentoDTO equipamento) {
        return repository.editEquipamento(equipamento);
    }
    
    public String deleteEquipamento(int id){
        return repository.deleteEquipamento(id);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.metodologia_agil.service;

import com.main.metodologia_agil.model.EquipamentoDTO;
import com.main.metodologia_agil.model.RelatorioDTO;
import com.main.metodologia_agil.repositoy.DepartamentoDAO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartamentoService {
    @Autowired
    private DepartamentoDAO repository;
    
    public List<EquipamentoDTO> listFilterEquipamentos(int id) {
        return repository.listFilterEquipamentos(id);
    }
    
    public EquipamentoDTO getEquipamentoCodigo(String codigo) {
        return repository.getEquipamentoCodigo(codigo);
    }
    
    public List<RelatorioDTO> relatorioDepartamento() {
        return repository.relatorioDepartamento();
    }
}

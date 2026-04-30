/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.metodologia_agil.service;

import com.main.metodologia_agil.model.EquipamentoDTO;
import com.main.metodologia_agil.repositoy.EquipamentoDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author gaigu
 */
@Service
public class EquipamentoService {
    
    @Autowired
    private EquipamentoDAO dao;
    
        public void editar(EquipamentoDTO equipamento) {
        dao.editar(equipamento);
    }
}

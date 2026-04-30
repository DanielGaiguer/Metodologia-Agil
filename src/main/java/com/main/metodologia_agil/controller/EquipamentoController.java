/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.metodologia_agil.controller;

import com.main.metodologia_agil.model.EquipamentoDTO;
import com.main.metodologia_agil.service.EquipamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Aluno
 */
@RestController
@RequestMapping("/api/equipamentos")
public class EquipamentoController {
    
    @Autowired
    private EquipamentoService service;
    
    @PutMapping("/{id}")
    public String editar(@PathVariable int id, @RequestBody EquipamentoDTO equipamento) {
    equipamento.setId(id);
    service.editar(equipamento);
    return "Equipamento alterado";
}
}

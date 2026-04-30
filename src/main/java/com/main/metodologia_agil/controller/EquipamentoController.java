
package com.main.metodologia_agil.controller;

import com.main.metodologia_agil.model.EquipamentoDTO;
import com.main.metodologia_agil.service.EquipamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/equipamentos")
public class EquipamentoController {
    @Autowired
    private EquipamentoService service;
    
    @PostMapping
    public String addEquipamento(@RequestBody EquipamentoDTO equipamento) {
        return service.addEquipamento(equipamento);
    }
}

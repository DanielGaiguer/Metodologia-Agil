
package com.main.metodologia_agil.controller;

import com.main.metodologia_agil.model.EquipamentoDTO;
import com.main.metodologia_agil.model.EquipamentoDepartamentoDTO;
import com.main.metodologia_agil.service.EquipamentoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/equipamentos")
public class EquipamentoController {
    @Autowired
    private EquipamentoService service;
    
    @GetMapping
    public List<EquipamentoDepartamentoDTO> listEquipamentos(){
        return service.listEquipamentos();
    }
    
    @PostMapping
    public String addEquipamento(@RequestBody EquipamentoDTO equipamento) {
        return service.addEquipamento(equipamento);
    }
    
    @PutMapping("/{id}")
    public String editEquipamento(@PathVariable int id, @RequestBody EquipamentoDTO equipamento){
        equipamento.setId(id);
        return service.editEquipamento(equipamento);
    }
    
    @DeleteMapping("/{id}")
    public String deleteEquipamento(@PathVariable int id){
        return service.deleteEquipamento(id);
    }
}

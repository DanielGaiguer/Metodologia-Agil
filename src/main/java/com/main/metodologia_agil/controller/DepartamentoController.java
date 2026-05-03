/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.metodologia_agil.controller;

import com.main.metodologia_agil.model.EquipamentoDTO;
import com.main.metodologia_agil.model.RelatorioDTO;
import com.main.metodologia_agil.service.DepartamentoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api")
public class DepartamentoController {
    @Autowired
    private DepartamentoService service;
    
    @GetMapping("/departamentos/{id}/equipamentos")
    public List<EquipamentoDTO> listFilterEquipamentos(@PathVariable int id) {
        return service.listFilterEquipamentos(id);
    }
    
    @GetMapping("/relatorios/contagem-por-departamento")
    public List<RelatorioDTO> relatorioDepartamento(){
        return service.relatorioDepartamento();
    }
    
    @GetMapping("/equipamentos/busca")
    public EquipamentoDTO getEquipamentoCodigo(@RequestParam String codigo) {
        return service.getEquipamentoCodigo(codigo);
    }
}

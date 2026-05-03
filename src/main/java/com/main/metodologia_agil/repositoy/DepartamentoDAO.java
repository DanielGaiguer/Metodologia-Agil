/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.metodologia_agil.repositoy;

import com.main.metodologia_agil.model.EquipamentoDTO;
import com.main.metodologia_agil.model.RelatorioDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class DepartamentoDAO {
    public List<EquipamentoDTO> listFilterEquipamentos(int id) {
        List<EquipamentoDTO> equipamentos = new ArrayList<EquipamentoDTO>();
        try{
            Connection conn = Conexao.conectar();
            
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("Select * from equipamento where id_departamento = ?");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            
            while (rs.next()){
                EquipamentoDTO equipamento = new EquipamentoDTO();
                equipamento.setId(rs.getInt("id"));
                equipamento.setCodigoPatrimonio(rs.getString("codigo_patrimonio"));
                equipamento.setTipo(rs.getString("tipo"));
                equipamento.setMarca(rs.getString("marca"));
                equipamento.setIdDepartamento(rs.getInt("id_departamento"));
                equipamentos.add(equipamento);
            }
         
        }catch(SQLException e){
            e.printStackTrace();
        }
        
        return equipamentos;
    }
    
    public EquipamentoDTO getEquipamentoCodigo(String codigo){
        EquipamentoDTO equipamento = new EquipamentoDTO();
        try{
            Connection conn = Conexao.conectar();
            
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("Select * from equipamento where codigo_patrimonio = ?");
            stmt.setString(1, codigo);
            rs = stmt.executeQuery();
            
            while (rs.next()){
                equipamento.setId(rs.getInt("id"));
                equipamento.setCodigoPatrimonio(rs.getString("codigo_patrimonio"));
                equipamento.setTipo(rs.getString("tipo"));
                equipamento.setMarca(rs.getString("marca"));
                equipamento.setIdDepartamento(rs.getInt("id_departamento"));
            }
            
            return equipamento;
        }catch(SQLException e){
            e.printStackTrace();
        }
        
        return equipamento;
    }
    
    public List<RelatorioDTO> relatorioDepartamento() {
        List<RelatorioDTO> relatorios = new ArrayList<RelatorioDTO>();
         try{
            Connection conn = Conexao.conectar();
            
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("Select nome as nomeDepartamento, count(departamento.id) as totalDepartamento from departamento left join equipamento on id_departamento = departamento.id group by departamento.nome");
            rs = stmt.executeQuery();
            
            while (rs.next()){
                RelatorioDTO relatorio = new RelatorioDTO();
                relatorio.setDepartamento(rs.getString("nomeDepartamento"));
                relatorio.setTotalEquipamentos(rs.getInt("totalDepartamento"));
                relatorios.add(relatorio);
            }
            
        }catch(SQLException e){
            e.printStackTrace();
        }
        
        return relatorios;
    }
}

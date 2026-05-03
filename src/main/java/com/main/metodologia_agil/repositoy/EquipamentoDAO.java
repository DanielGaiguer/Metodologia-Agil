/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.metodologia_agil.repositoy;

import com.main.metodologia_agil.model.EquipamentoDTO;
import com.main.metodologia_agil.model.EquipamentoDepartamentoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class EquipamentoDAO {
    public String addEquipamento(EquipamentoDTO equipamento){
        try{
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            
            stmt = conn.prepareStatement("insert into equipamento (codigo_patrimonio, tipo, marca, id_departamento) values (?, ?, ?, ?)");
            
            stmt.setString(1, equipamento.getCodigoPatrimonio());
            stmt.setString(2, equipamento.getTipo());
            stmt.setString(3, equipamento.getMarca());
            stmt.setInt(4, equipamento.getIdDepartamento());
            
            stmt.executeUpdate();
            
            
        }catch(SQLException e){
            e.printStackTrace();
            return "Erro ao adicionar equipamento";
        }
        
        return "Equipamento adicionado com sucesso.";
    }
    
    public List<EquipamentoDepartamentoDTO> listEquipamentos() {
        List<EquipamentoDepartamentoDTO> equipamentos = new ArrayList<>();
        try{
            Connection conn = Conexao.conectar();
            
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("Select * from equipamento inner join departamento on equipamento.id_departamento = departamento.id");
            rs = stmt.executeQuery();
            
            while (rs.next()){
                EquipamentoDepartamentoDTO equipamento = new EquipamentoDepartamentoDTO();
                equipamento.setId(rs.getInt("id"));
                equipamento.setCodigoPatrimonio(rs.getString("codigo_patrimonio"));
                equipamento.setTipo(rs.getString("tipo"));
                equipamento.setMarca(rs.getString("marca"));
                equipamento.setNomeDepartamento(rs.getString("nome"));
                equipamento.setAndar(rs.getInt("andar"));
                equipamentos.add(equipamento);
            }
         
        }catch(SQLException e){
            e.printStackTrace();
        }
        
        return equipamentos;
    }
    
    public String editEquipamento(EquipamentoDTO equipamento) {
        try{
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            
            stmt = conn.prepareStatement("update equipamento set codigo_patrimonio = ?, tipo = ?, marca = ?, id_departamento = ? where id = ?");
            
            stmt.setString(1, equipamento.getCodigoPatrimonio());
            stmt.setString(2, equipamento.getTipo());
            stmt.setString(3, equipamento.getMarca());
            stmt.setInt(4, equipamento.getIdDepartamento());
            stmt.setInt(5, equipamento.getId());
            
            stmt.executeUpdate();
            
            
        }catch(SQLException e){
            e.printStackTrace();
            return "Erro ao atualizar equipamento";
        }
        
        return "Equipamento atualizado com sucesso.";
    }
    
    public boolean IdDepartamentoExiste(int id){
         try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM departamento where id = ?");
            ResultSet rs = null;
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();

            if(rs.next()) {
                return true;
            }

        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    
        return false;
    }
    
    public String deleteEquipamento(int id) {
          try{
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            
            stmt = conn.prepareStatement("delete from equipamento where id = ?");
            
            stmt.setInt(1, id);
            
            stmt.executeUpdate();

            
        }catch(SQLException e){
            e.printStackTrace();
            return "Erro ao deletar equipamento";
        }
        
        return "Equipamento deletado com sucesso.";
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.metodologia_agil.repositoy;

import com.main.metodologia_agil.model.EquipamentoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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

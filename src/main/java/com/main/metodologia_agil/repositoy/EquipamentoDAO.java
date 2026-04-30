/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.metodologia_agil.repositoy;

import com.main.metodologia_agil.model.EquipamentoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.springframework.stereotype.Repository;

@Repository
public class EquipamentoDAO {

    
    public void editar (EquipamentoDTO equipamento) {
                try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(
                "UPDATE equipamento SET codigo_patrimonio=?, tipo=?, marca=?, id_departamento=? WHERE id=?"
            );
            stmt.setString(1, equipamento.getCodigo_patrimonio());
            stmt.setString(2, equipamento.getTipo());
            stmt.setString(3, equipamento.getMarca());
            stmt.setInt(4, equipamento.getId_departamento());
            stmt.setInt(5, equipamento.getId());
            
            stmt.executeUpdate();
            stmt.close();
            conn.close();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}

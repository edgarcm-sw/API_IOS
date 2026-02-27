/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.lasalle.controller;

import java.util.List;
import org.lasalle.model.Auto;
import java.sql.Connection;
import org.lasalle.connection.ConnectionMysql;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author edgar
 */
public class ControllerAuto {
    
    public List<Auto> getAll() throws SQLException {
        String sql = "SELECT * FROM Auto";
        ConnectionMysql connMysql = new ConnectionMysql();
        Connection conn = connMysql.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();
        
        List<Auto> lista = new ArrayList<>();
        
        while(rs.next()) {
            Auto auto = new Auto();
            auto.setIdAuto(rs.getInt("idAuto"));
            auto.setMarca(rs.getString("anio"));
            auto.setModelo(rs.getString("modelo"));
            auto.setPuertas(rs.getInt("puertas"));
            lista.add(auto);
        }
        
        rs.close();
        conn.close();
        connMysql.close();
        return lista;
        
    }
}

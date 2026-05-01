/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metadata;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.ResultSetMetaData;

/**
 *
 * @author yeferson
 */
public class Conexion {
    private static final String url = "jdbc:postgresql://localhost:5432/zoomascotas";
    private static final String usuario = "postgres";
    private static final String password = "2468";
    
    public Conexion(){
        
    }
  
    
    private static Connection conexion(){
        Connection conn = null;
        try{
           conn = DriverManager.getConnection( url, usuario, password);
            System.out.println("Conexion exitosa");
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return conn;
    }
    
    public void consulta(String query){
        //ResultSet rs = null;
        try(Connection conn = conexion();
           PreparedStatement ps = conn.prepareStatement(query)){
            
           ResultSet rs = ps.executeQuery();
           ResultSetMetaData rsm = rs.getMetaData();
            
            int cantidadColumnas = rsm.getColumnCount();
            
            String[] columNames = new String[rsm.getColumnCount()];
            String cadena = "";
            
            for( int i = 0; i < columNames.length; i++){
                
                cadena += "\t"+rsm.getColumnName(i+1);
                //columNames[i] = rsm.getColumnClassName(i + 1);
            }
            
            
            System.out.println("Cantidad de columnas: "+cantidadColumnas);
            System.out.println(cadena);
            
            //System.out.println("consulta hechas");
       }catch(SQLException ex){
           ex.printStackTrace();
       }
       // return rs;
    }
    
}

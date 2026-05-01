/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package metadata;

/**
 *
 * @author yeferson
 */
public class MetaData {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Conexion con = new Conexion();
        
        con.consulta("select * from cuidador;");
        
        
    }
    
}

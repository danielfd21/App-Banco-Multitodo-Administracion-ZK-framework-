/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import Model.DepartamentoKey;
import java.util.List;
import java.sql.*;
import java.util.AbstractList;
import java.util.ArrayList;

/**
 *
 * @author ferna
 */
public class DepartamentoRepository {
    
    public List<DepartamentoKey> getListaDepartamentos(){
        
        
        List<DepartamentoKey> lista_departamento = new ArrayList<>();
        
       
        
        try{
            
           Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
           Connection conexion = DriverManager.getConnection("jdbc:sqlserver://DANIELF\\SQLEXPRESS;databaseName=Inicio_multitodo;user=nuevo_usuario;password=TuClaveSegura123;trustServerCertificate=true");  
            
            
            
           
            PreparedStatement listar = conexion.prepareStatement("SELECT * FROM Departamentos");
            
            ResultSet listado = listar.executeQuery();
            
            while(listado.next()){
                
               DepartamentoKey nuevo_departamento_key = new DepartamentoKey(listado.getInt(1),listado.getString(2));
                
               lista_departamento.add(nuevo_departamento_key);
                
            }
            
            
        }catch(Exception e){
            
            System.out.println("error lista departamentos" + e.getMessage());
            
        }
        
        
        return lista_departamento;
    }
    
    
}

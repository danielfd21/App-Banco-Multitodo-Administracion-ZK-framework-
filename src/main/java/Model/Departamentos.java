package Model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ferna
 */
public class Departamentos {
    
    private int id_departamento;
    
    private String nombre_departamento;

    private JefeDepartamento jefe_departamento;

    
    public Departamentos(){
        
    }
    
    public Departamentos(int id_departamento, String nombre_departamento, JefeDepartamento jefe_departamento) {
        this.id_departamento = id_departamento;
        this.nombre_departamento = nombre_departamento;
        this.jefe_departamento = jefe_departamento;
    }

    public int getId_departamento() {
        return id_departamento;
    }

    public String getNombre_departamento() {
        return nombre_departamento;
    }

    public JefeDepartamento getJefe_departamento() {
        return jefe_departamento;
    }

    public void setId_departamento(int id_departamento) {
        this.id_departamento = id_departamento;
    }

    public void setNombre_departamento(String nombre_departamento) {
        this.nombre_departamento = nombre_departamento;
    }

    public void setJefe_departamento(JefeDepartamento jefe_departamento) {
        this.jefe_departamento = jefe_departamento;
    }
    
    
}

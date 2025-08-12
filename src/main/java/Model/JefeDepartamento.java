package Model;

import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ferna
 */
public class JefeDepartamento {
    
     private String cedula;
    
    private String nombre;
    
    private String apellidos;

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setFecha_de_nacimeinto(LocalDate fecha_de_nacimeinto) {
        this.fecha_de_nacimeinto = fecha_de_nacimeinto;
    }
    
    private String correo;
    
    private LocalDate fecha_de_nacimeinto;

    
    public JefeDepartamento(){
        
    }
    
    
    public JefeDepartamento(String cedula, String nombre, String apellidos, String correo, LocalDate fecha_de_nacimeinto) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correo = correo;
        this.fecha_de_nacimeinto = fecha_de_nacimeinto;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public LocalDate getFecha_de_nacimeinto() {
        return fecha_de_nacimeinto;
    }
    
    
}

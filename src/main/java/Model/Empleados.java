package Model;


import java.time.LocalDate;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.NotifyChange;
import org.zkoss.zul.Messagebox;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ferna
 */
public class Empleados {
    
    private String cedula;
    
    private String nombre;
    
    private String apellidos;
    
    private String correo;
    
    private LocalDate fecha_de_nacimeinto;
    
    private Departamentos departamento;
    
    private String Clave;

    
    public Empleados(){
        
    }
    
    
    public Empleados(String cedula, String nombre, String apellidos, String correo, LocalDate fecha_de_nacimeinto, String Clave, Departamentos departamento) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correo = correo;
        this.fecha_de_nacimeinto = fecha_de_nacimeinto;
        this.Clave = Clave;
        this.departamento = departamento;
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

    public String getClave() {
        return Clave;
    }

    public Departamentos getDepartamento() {
        return departamento;
    }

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

    public void setClave(String Clave) {
        this.Clave = Clave;
    }

    public void setDepartamento(Departamentos departamento) {
        this.departamento = departamento;
    }
    
    
    
    
    
    
    
    
    
    
}

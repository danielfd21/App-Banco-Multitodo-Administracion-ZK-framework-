/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ViewModel;

import Model.Empleados;
import Repository.EmpleadoRepository;
import Service.EmpleadosService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.zkoss.bind.BindUtils;
import org.zkoss.bind.annotation.BindingParam;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.NotifyChange;

/**
 *
 * @author ferna
 */
public class EditarVM {

    private String cedula;
    private String apellidos;
    private List<Empleados> lista_empleados;

    EmpleadosService ser_emp = new EmpleadosService();
    EmpleadoRepository repo_emp = new EmpleadoRepository();

    public String getCedula() {
        return cedula;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

}

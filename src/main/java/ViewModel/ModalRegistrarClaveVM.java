/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ViewModel;

import Repository.EmpleadoRepository;
import Service.EmpleadosService;
import org.zkoss.bind.annotation.BindingParam;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.NotifyChange;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Window;

/**
 *
 * @author ferna
 */
public class ModalRegistrarClaveVM {

    private String cedula = "";
    private String clave = "";
    private String mensaje = "";

    EmpleadosService ser_emp = new EmpleadosService();

    @Command
    @NotifyChange({"mensaje","clave"})
    public void onVerificarClave() {

        if (cedula == null || cedula.isEmpty()) {

            setMensaje("Por favor llene todos los campos");
            return;
        }

        String clave_receptada = ser_emp.ActualizarClave(cedula);

        
        switch(clave_receptada){
            
            case "Lo sentimos ha ocurrido un error al actualizar la clave": Messagebox.show(clave_receptada, "Lo sentimos", Messagebox.OK, Messagebox.EXCLAMATION); break;
            case "El empleado no se encuentra previamente registrado": Messagebox.show(clave_receptada, "Lo sentimos", Messagebox.OK, Messagebox.EXCLAMATION); break;
            
            default: setClave(clave_receptada);setMensaje("Clave Generada con exito");
        
        }
        
        
    }
    
    @Command
    public void onCerrarModal(@BindingParam("win") Window win){
        
        win.detach();
        
        
    }
    
    

    public String getCedula() {
        return cedula;
    }

    public String getClave() {
        return clave;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

}

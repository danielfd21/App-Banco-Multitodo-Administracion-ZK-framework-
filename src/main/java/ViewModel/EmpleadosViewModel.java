/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ViewModel;

import Service.EmpleadosService;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.NotifyChange;
import org.zkoss.zk.ui.Execution;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zul.Messagebox;

/**
 *
 * @author ferna
 */
public class EmpleadosViewModel {
    
    
    private String cedula = "";
    
    private String clave = "";
    
    private String mensaje = "";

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
    
    
    
    EmpleadosService ser_emp = new EmpleadosService();
    
    @Command
    @NotifyChange("mensaje")
    public void Ingresar(){
     
   
    
        
        if(cedula == null || cedula.isEmpty() || clave == null || clave.isEmpty()){
            
            setMensaje("Por favor llene todos los camps");
            return;
            
        }
       
        String departamento = ser_emp.VerificarCredenciales(cedula, clave);
        
        
        if(departamento.equals("El usuario o clave son incorrectos")){
            
            setMensaje(departamento);
            return;
        }
        
        
        switch(departamento){
            
            case "Gerencia":  Executions.sendRedirect("Gerencia/index.zul"); break;
            case "Contabilidad":  Messagebox.show(departamento); break;
            
            default:  Messagebox.show("Lo sentimos por el momento no existe una pagina para su departamento","advertencia",Messagebox.OK,Messagebox.EXCLAMATION);
        }
        
       
    }
        
        
        
    
    
    
}

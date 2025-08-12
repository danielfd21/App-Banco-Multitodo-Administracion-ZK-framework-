
package controllers;

import Service.EmpleadosService;
import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Textbox;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zul.Label;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ferna
 */
public class AutentificacionControler extends SelectorComposer{
    
    @Wire
    private Textbox txt_usuario;
    
    @Wire
    private Textbox txt_clave;
    
    @Wire
    private Label Usuario;
    
    
    EmpleadosService ser_emp = new EmpleadosService();
    
    
    @Override
    public void doAfterCompose(Component comp) throws Exception {
        super.doAfterCompose(comp);
        
       
    }
    
    

    
     @Listen("onClick=#btnIngresar")
    public void btnIngresar(){
        
    
        String usuario = txt_usuario.getValue();
        String clave = txt_clave.getValue();
        
        System.out.println("controller.AutentificacionControler.onClick$btnIngresar() asadasdasd");
        
        if(usuario.isEmpty() || clave.isEmpty()){
            
            Messagebox.show("por favor llene todos los campos","Advertencia",Messagebox.OK,Messagebox.EXCLAMATION);
            return;
            
        }
       
        String departamento = ser_emp.VerificarCredenciales(usuario, clave);
        
        
        if(departamento.equals("El usuario o clave son incorrectos")){
            
            Messagebox.show(departamento,"advertencia",Messagebox.OK,Messagebox.EXCLAMATION);
            return;
        }
        
        
        switch(departamento){
            
            case "Gerencia":  Messagebox.show(departamento,"advertencia",Messagebox.OK,Messagebox.EXCLAMATION); break;
            case "Contabilidad":  Messagebox.show(departamento,"advertencia",Messagebox.OK,Messagebox.EXCLAMATION); break;
            
            default:  Messagebox.show("Lo sentimos por el momento no existe una pagina para su departamento","advertencia",Messagebox.OK,Messagebox.EXCLAMATION);
        }
        
       
    }
    
    
    
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ViewModel;

import Model.Empleados;
import Repository.EmpleadoRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.mail.Message;
import org.zkoss.bind.annotation.BindingParam;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.GlobalCommand;
import org.zkoss.bind.annotation.Init;
import org.zkoss.bind.annotation.NotifyChange;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.EventListener;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Window;
import org.zkoss.bind.BindUtils;

/**
 *
 * @author ferna
 */
public class ListaEmpleadosVM {

    private List<Empleados> lista_empleados;
    private String apellidos = "";
    private String cedula = "";

    EmpleadoRepository repo_emp = new EmpleadoRepository();

    @Init
    public void Inicializar() {

        lista_empleados = new ArrayList<>();
        lista_empleados = repo_emp.getListaEmpleados();

    }

    @Command
    @NotifyChange({"lista_empleados"})
    public void onBuscar() {

        lista_empleados = new ArrayList<>();

        lista_empleados = repo_emp.getListaEmpleados();

        if (cedula == null && apellidos == null || cedula.trim().isEmpty() && apellidos.trim().isEmpty()) {

            Messagebox.show("Por favor llene todos los campos");
            return;
        }

        if (cedula != null && !cedula.trim().isEmpty()) {

            lista_empleados = lista_empleados.stream().filter(e -> e.getCedula().contains(cedula.toUpperCase())).collect(Collectors.toList());
        }

        if (apellidos != null && !apellidos.trim().isEmpty()) {

            lista_empleados = lista_empleados.stream().filter(e -> e.getApellidos().toUpperCase().contains(apellidos.toUpperCase())).collect(Collectors.toList());
        }

        if (lista_empleados == null || lista_empleados.isEmpty()) {

            Messagebox.show("No se han encontrado resultados");

        }

    }

   
      @Command
    public void onEliminar(@BindingParam("objeto") Empleados empleados) {
        Messagebox.show(
    "¿Está seguro de eliminar el empleado: " + empleados.getNombre() + "?",
    "Eliminar",
    new Messagebox.Button[] { Messagebox.Button.YES, Messagebox.Button.NO },
    Messagebox.EXCLAMATION,
    new EventListener<Messagebox.ClickEvent>() {
        @Override
        public void onEvent(Messagebox.ClickEvent event) throws Exception {
            if (event.getButton() == Messagebox.Button.YES) {
                boolean eliminado = repo_emp.deleteEmpleados(empleados);
                if (eliminado) {
                    lista_empleados = repo_emp.getListaEmpleados();
                    BindUtils.postNotifyChange(null, null, this, "lista_empleados");
                    Messagebox.show("Empleado eliminado con éxito");
                } else {
                    Messagebox.show("Lo sentimos, ha ocurrido un error");
                }
            }
        }
    }
);
    }
     
    @Command
    public void onRedireccionar(@BindingParam("objeto") Empleados empleado) {

        Map<String, Object> args = new HashMap();
        args.put("modal", true);
        args.put("objeto", empleado);
        Window modal = (Window) Executions.createComponents("/Gerencia/Registro.zul", null, args);
        modal.doModal();

    }

    public List<Empleados> getLista_empleados() {
        return lista_empleados;
    }

    public void setLista_empleados(List<Empleados> lista_empleados) {
        this.lista_empleados = lista_empleados;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCedula() {
        return cedula;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

}

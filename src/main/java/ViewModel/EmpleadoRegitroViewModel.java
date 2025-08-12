/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ViewModel;

import Model.DepartamentoKey;
import Model.Departamentos;
import Model.Empleados;
import Repository.DepartamentoRepository;
import Repository.EmpleadoRepository;
import Service.EmpleadosService;
import java.time.LocalDate;
import java.time.ZoneId;
import static java.time.temporal.TemporalQueries.localDate;
import java.util.ArrayList;
import java.util.List;
import org.zkoss.bind.annotation.BindingParam;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.ExecutionArgParam;
import org.zkoss.bind.annotation.Init;
import org.zkoss.bind.annotation.NotifyChange;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zul.Messagebox;
import org.zkoss.zul.Window;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

/**
 *
 * @author ferna
 */
public class EmpleadoRegitroViewModel {

    private String cedula = "";

    private String nombre = "";

    private String apellidos = "";

    private String correo = "";

    private Date fecha_de_nacimeinto = null;

    private String Clave = "";

    private int id_departamento = 0;

    private String mensaje = "";

    private DepartamentoKey departamento_key = new DepartamentoKey();

    private List<DepartamentoKey> lista_departamento_key = new ArrayList<>();

    private boolean modal;

    private Empleados objeto_empleado;

    private boolean nuevo;

    EmpleadosService ser_emp = new EmpleadosService();
    DepartamentoRepository repo_dep = new DepartamentoRepository();

    @Init
    @NotifyChange({"lista_departamento_key", "modal", "departamento_key"})
    public void Inicializar(@ExecutionArgParam("modal") Boolean modalParam, @ExecutionArgParam("objeto") Empleados empleado) {

        this.modal = modalParam != null ? modalParam : false;

        setLista_departamento_key(repo_dep.getListaDepartamentos());

        departamento_key = lista_departamento_key.get(0);

        if (empleado != null) {

            LocalDate fecha = empleado.getFecha_de_nacimeinto();
            Date fechaConvertida = Date.from(fecha.atStartOfDay(ZoneId.systemDefault()).toInstant());

            setCedula(empleado.getCedula());
            setNombre(empleado.getNombre());
            setApellidos(empleado.getApellidos());
            setCorreo(empleado.getCorreo());

            setFecha_de_nacimeinto(fechaConvertida);

            for (DepartamentoKey row : lista_departamento_key) {

                if (row.getId_departamento() == empleado.getDepartamento().getId_departamento()) {

                    departamento_key = row;
                    break;
                }

            }

            setNuevo(false);
            setObjeto_empleado(empleado);
        }else{
            setNuevo(true);
        }

    }

    @Command
    @NotifyChange("mensaje")
    public void Registrar() {

        if (nuevo) {

            if (cedula == null || cedula.isEmpty() || nombre == null || nombre.isEmpty() || apellidos == null || apellidos.isEmpty() || correo == null || correo.isEmpty() || fecha_de_nacimeinto == null || Clave == null || Clave.isEmpty() || departamento_key.getId_departamento() < 1) {

                SetMensaje("Por favor llene todos los campos");

                return;
            }

            Departamentos nuevo_departamento = new Departamentos();

            nuevo_departamento.setId_departamento(departamento_key.getId_departamento());

            LocalDate fecha_formateada = fecha_de_nacimeinto.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            Empleados nuevo_empleado = new Empleados(cedula.trim(), nombre.trim(), apellidos.trim(), correo.trim(), fecha_formateada, Clave.trim(), nuevo_departamento);

            String mensaje_registro = ser_emp.RegistrarEmpleado(nuevo_empleado);

            SetMensaje(mensaje_registro);
        } else {

            if (cedula == null || cedula.isEmpty() || nombre == null || nombre.isEmpty() || apellidos == null || apellidos.isEmpty() || correo == null || correo.isEmpty() || fecha_de_nacimeinto == null || departamento_key.getId_departamento() < 1) {

                SetMensaje("Por favor llene todos los campos");

                return;
            }
            Departamentos nuevo_departamento = new Departamentos();

            nuevo_departamento.setId_departamento(departamento_key.getId_departamento());

            LocalDate fecha_formateada = fecha_de_nacimeinto.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            Empleados nuevo_empleado = new Empleados(cedula, nombre, apellidos, correo, fecha_formateada, Clave, nuevo_departamento);

            String mensaje_actualizar = ser_emp.ActualizarEmpleado(nuevo_empleado,objeto_empleado);

            SetMensaje(mensaje_actualizar);

        }

    }
    
    
   

    @Command
    public void onRedireccionar() {

        Window modal = (Window) Executions.createComponents("/Componentes/Modal/ModalRegistrarClave.zul", null, null);
        modal.doModal();

    }

    @Command
    public void onCerrarModal(@BindingParam("win") Window win) {

        win.detach();

    }

    public List<DepartamentoKey> getLista_departamento_key() {
        return lista_departamento_key;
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

    public Date getFecha_de_nacimeinto() {
        return fecha_de_nacimeinto;
    }

    public String getClave() {
        return Clave;
    }

    public int getId_departamento() {
        return id_departamento;
    }

    public DepartamentoKey getDepartamento_key() {
        return departamento_key;
    }

    public boolean isModal() {
        return modal;
    }

    public String getMensaje() {

        return mensaje;
    }

    public Empleados getObjeto_empleado() {
        return objeto_empleado;
    }

    public boolean isNuevo() {
        return nuevo;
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

    public void setFecha_de_nacimeinto(Date fecha_de_nacimeinto) {
        this.fecha_de_nacimeinto = fecha_de_nacimeinto;
    }

    public void setClave(String Clave) {
        this.Clave = Clave;
    }

    public void setId_departamento(int id_departamento) {
        this.id_departamento = id_departamento;
    }

    public void SetMensaje(String mensaje) {

        this.mensaje = mensaje;
    }

    public void setLista_departamento_key(List<DepartamentoKey> lista_departamento_key) {
        this.lista_departamento_key = lista_departamento_key;
    }

    public void setDepartamento_key(DepartamentoKey departamento_key) {
        this.departamento_key = departamento_key;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public void setModal(boolean modal) {
        this.modal = modal;
    }

    public void setObjeto_empleado(Empleados objeto_empleado) {
        this.objeto_empleado = objeto_empleado;
    }

    public void setNuevo(boolean nuevo) {
        this.nuevo = nuevo;
    }

}

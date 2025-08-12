/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.Empleados;
import Repository.EmpleadoRepository;
import java.util.Random;
import javax.transaction.Transactional;

/**
 *
 * @author ferna
 */
public class EmpleadosService {

    EmpleadoRepository repo_emp = new EmpleadoRepository();

    public String VerificarCredenciales(String cedula, String clave) {

        String departamento = "";

        Empleados empleado = repo_emp.EmpleadosFindByCedulaAndClave(cedula, clave);

        if (empleado == null) {

            return "El usuario o clave son incorrectos";
        }

        departamento = empleado.getDepartamento().getNombre_departamento();

        return departamento;

    }

    public String RegistrarEmpleado(Empleados empleado) {

        String mensaje = "";

        if (empleado == null || empleado.getCedula() == null || empleado.getCorreo() == null) {

            return "Por favor ingrese todos los datos del empleado";
        }

        String cedula = empleado.getCedula();

        String correo = empleado.getCorreo();

        Empleados verificar_empleado = repo_emp.EmpleadosFindByCampo("Empleados.Cedula", cedula);

        if (verificar_empleado != null) {

            return "La cedula del empleado ya se encuentra previamente registrada";
        }

        Empleados verificar_empleado_correo = repo_emp.EmpleadosFindByCampo("Empleados.Correo", correo);

        if (verificar_empleado_correo != null) {

            return "El correo del empleado ya se encuentra previamente registrado";
        }

        boolean registrar = repo_emp.InsertEmpleado(empleado);

        if (registrar) {

            mensaje = "Empleado Registrado con exito";
        } else {
            mensaje = "Lo sentimos ha ocurrido un error";
        }

        return mensaje;

    }

    public String ActualizarEmpleado(Empleados empleado, Empleados empleado_actual) {

        String mensaje = "";

        if (empleado == null || empleado.getCedula() == null || empleado.getCorreo() == null) {

            return "Por favor ingrese todos los datos del empleado";
        }

        if (!empleado.getCorreo().trim().equals(empleado_actual.getCorreo())) {
            String correo = empleado.getCorreo();

            Empleados verificar_empleado_correo = repo_emp.EmpleadosFindByCampo("Empleados.Correo", correo);

            if (verificar_empleado_correo != null) {

                return "El correo del empleado ya se encuentra previamente registrado";
            }

        }

        boolean actualizar = repo_emp.UpdateEmpleados(empleado);

        if (actualizar) {

            mensaje = "Empleado Actualizado con exito";
        } else {
            mensaje = "Lo sentimos ha ocurrido un error";
        }

        return mensaje;

    }

    public String ActualizarClave(String cedula) {

        Empleados empleado = repo_emp.EmpleadosFindByCampo("Empleados.Cedula", cedula);

        if (empleado == null) {

            return "El empleado no se encuentra previamente registrado";
        }

        String clave = "";

        String minusculas = "abcdefghijklmnopqrstuwxyz";
        String mayusculas = minusculas.toUpperCase();
        String numeros = "1234567890";
        String caracteres = "@#_-";

        String cadena = minusculas + mayusculas + numeros + caracteres;

        String may = ".*[A-Z].*";
        String min = ".*[a-z].*";
        String numero = ".*[0-9].*";
        String car = ".*[@#_-].*";

        String clave_temp = "";

        boolean bandera = false;

        Random aleatorio = new Random();

        while (bandera == false) {

            for (int i = 0; i < 16; i++) {

                int pos = aleatorio.nextInt(cadena.length());
                char val = cadena.charAt(pos);
                clave_temp += val;

            }

            if (clave_temp.matches(may) && clave_temp.matches(min) && clave_temp.matches(numero) && clave_temp.matches(car)) {

                clave = clave_temp;
                bandera = true;
            } else {
                clave_temp = "";
                bandera = false;
            }

        }

        boolean update = repo_emp.updateClaveEmpleados(cedula, clave);

        if (!update) {

            clave = "Lo sentimos ha ocurrido un error al actualizar la clave";

        }

        return clave;
    }

}

package Repository;

import Model.Departamentos;
import Model.Empleados;
import Model.JefeDepartamento;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.transaction.Transactional;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author ferna
 */
public class EmpleadoRepository {

    public Empleados EmpleadosFindByCedulaAndClave(String cedula, String clave) {

        Empleados empleado = null;

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            Connection conexion = DriverManager.getConnection("jdbc:sqlserver://DANIELF\\SQLEXPRESS;databaseName=Inicio_multitodo;user=nuevo_usuario;password=TuClaveSegura123;trustServerCertificate=true");
            PreparedStatement llenar_empleado = conexion.prepareStatement("select * from Empleados INNER JOIN Departamentos ON Empleados.Id_departamento = Departamentos.Id_departamento INNER JOIN Jefe_Departamentos ON Departamentos.Cedula = Jefe_Departamentos.Cedula where Empleados.Cedula = ? AND Empleados.Clave = ? ");
            llenar_empleado.setString(1, cedula);
            llenar_empleado.setString(2, clave);
            ResultSet llenado = llenar_empleado.executeQuery();

            while (llenado.next()) {

                Departamentos nuevo_departamento = new Departamentos();

                nuevo_departamento.setId_departamento(llenado.getInt(8));
                nuevo_departamento.setNombre_departamento(llenado.getString(9));

                empleado = new Empleados(llenado.getString(1), llenado.getString(2), llenado.getString(3), llenado.getString(4), llenado.getDate(5).toLocalDate(), llenado.getString(6), nuevo_departamento);

            }

            llenado.close();
            llenar_empleado.close();
            conexion.close();

        } catch (Exception e) {

            System.out.println("error en llenar empleados" + e.getMessage());
        }

        return empleado;

    }

    public Empleados EmpleadosFindByCampo(String campo, String objeto) {

        Empleados empleado = null;

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            Connection conexion = DriverManager.getConnection("jdbc:sqlserver://DANIELF\\SQLEXPRESS;databaseName=Inicio_multitodo;user=nuevo_usuario;password=TuClaveSegura123;trustServerCertificate=true");
            PreparedStatement llenar_empleado = conexion.prepareStatement("select * from Empleados INNER JOIN Departamentos ON Empleados.Id_departamento = Departamentos.Id_departamento INNER JOIN Jefe_Departamentos ON Departamentos.Cedula = Jefe_Departamentos.Cedula where " + campo + " = ?");
            llenar_empleado.setString(1, objeto);

            ResultSet llenado = llenar_empleado.executeQuery();

            while (llenado.next()) {

                Departamentos nuevo_departamento = new Departamentos();

                nuevo_departamento.setId_departamento(llenado.getInt(8));
                nuevo_departamento.setNombre_departamento(llenado.getString(9));

                empleado = new Empleados(llenado.getString(1), llenado.getString(2), llenado.getString(3), llenado.getString(4), llenado.getDate(5).toLocalDate(), llenado.getString(6), nuevo_departamento);

            }

            llenado.close();
            llenar_empleado.close();
            conexion.close();

        } catch (Exception e) {

            System.out.println("error en llenar empleados" + e.getMessage());
        }

        return empleado;

    }

    public boolean InsertEmpleado(Empleados empleado) {
        boolean registrado = false;

        String cedula = empleado.getCedula();
        String nombre = empleado.getNombre();
        String apellido = empleado.getApellidos();
        String correo = empleado.getCorreo();
        LocalDate fecha_de_nacimiento = empleado.getFecha_de_nacimeinto();
        Date fecha_formateada = Date.valueOf(fecha_de_nacimiento);
        String clave = empleado.getClave();
        int Id_departamento = empleado.getDepartamento().getId_departamento();

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            Connection conexion = DriverManager.getConnection("jdbc:sqlserver://DANIELF\\SQLEXPRESS;databaseName=Inicio_multitodo;user=nuevo_usuario;password=TuClaveSegura123;trustServerCertificate=true");

            PreparedStatement insertar = conexion.prepareStatement("INSERT INTO Empleados VALUES(?,?,?,?,?,?,?)");
            insertar.setString(1, cedula);
            insertar.setString(2, nombre);
            insertar.setString(3, apellido);
            insertar.setString(4, correo);
            insertar.setDate(5, fecha_formateada);
            insertar.setInt(6, Id_departamento);
            insertar.setString(7, clave);

            int insertado = insertar.executeUpdate();

            registrado = insertado > 0;

        } catch (Exception e) {

            System.out.println("Error de insert" + e.getMessage());
            registrado = false;
        }

        return registrado;
    }

    public boolean updateClaveEmpleados(String cedula, String clave) {

        boolean actualizado = false;

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            Connection conexion = DriverManager.getConnection("jdbc:sqlserver://DANIELF\\SQLEXPRESS;databaseName=Inicio_multitodo;user=nuevo_usuario;password=TuClaveSegura123;trustServerCertificate=true");

            PreparedStatement actualizar = conexion.prepareStatement("UPDATE Empleados SET Clave = ? WHERE Cedula = ?");

            actualizar.setString(1, clave);
            actualizar.setString(2, cedula);

            int actualizar_ok = actualizar.executeUpdate();

            actualizado = actualizar_ok > 0;

        } catch (Exception e) {

            System.out.println("error update clave de empleados" + e.getMessage());
            actualizado = false;
        }

        return actualizado;

    }

    public List<Empleados> getListaEmpleados() {

        List<Empleados> lista_emplados = new ArrayList<>();

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            Connection conexion = DriverManager.getConnection("jdbc:sqlserver://DANIELF\\SQLEXPRESS;databaseName=Inicio_multitodo;user=nuevo_usuario;password=TuClaveSegura123;trustServerCertificate=true");

            PreparedStatement consultar = conexion.prepareStatement("select * from Empleados INNER JOIN Departamentos ON Empleados.Id_departamento = Departamentos.Id_departamento INNER JOIN Jefe_Departamentos ON Departamentos.Cedula = Jefe_Departamentos.Cedula ");

            ResultSet consultado = consultar.executeQuery();

            while (consultado.next()) {

                JefeDepartamento jefe_departamento = new JefeDepartamento();

                jefe_departamento.setCedula(consultado.getString(10));
                jefe_departamento.setNombre(consultado.getString(12));

                Departamentos departamento = new Departamentos(consultado.getInt(8), consultado.getString(9), jefe_departamento);

                Empleados empleado = new Empleados(consultado.getString(1), consultado.getString(2), consultado.getString(3), consultado.getString(4), consultado.getDate(5).toLocalDate(), consultado.getString(6), departamento);

                lista_emplados.add(empleado);
            }

        } catch (Exception e) {

            System.out.println("error en getListaEmpleados" + e.getMessage());

        }

        return lista_emplados;

    }

    public boolean UpdateEmpleados(Empleados empleado) {

        boolean actualizado = false;

        LocalDate fecha = empleado.getFecha_de_nacimeinto();
        Date fecha_formateada = Date.valueOf(fecha);

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            Connection conexion = DriverManager.getConnection("jdbc:sqlserver://DANIELF\\SQLEXPRESS;databaseName=Inicio_multitodo;user=nuevo_usuario;password=TuClaveSegura123;trustServerCertificate=true");
            PreparedStatement actualizar = conexion.prepareStatement("Update Empleados set Nombres = ?, Apellidos = ?,Correo = ?, Fecha_de_nacimiento = ?, Id_departamento = ? where cedula = ? ");
            actualizar.setString(1, empleado.getNombre());
            actualizar.setString(2, empleado.getApellidos());
            actualizar.setString(3, empleado.getCorreo());
            actualizar.setDate(4, fecha_formateada);
            actualizar.setInt(5, empleado.getDepartamento().getId_departamento());
            actualizar.setString(6, empleado.getCedula());

            int filas_actualizadas = actualizar.executeUpdate();

            actualizado = filas_actualizadas > 0;

        } catch (Exception e) {

            System.out.println("error en UpdateEmpleados" + e.getMessage());
            actualizado = false;
        }

        return actualizado;

    }

    public boolean deleteEmpleados(Empleados empleado) {

        boolean eliminado = false;
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            Connection conexion = DriverManager.getConnection("jdbc:sqlserver://DANIELF\\SQLEXPRESS;databaseName=Inicio_multitodo;user=nuevo_usuario;password=TuClaveSegura123;trustServerCertificate=true");
            PreparedStatement eliminar = conexion.prepareStatement("DELETE FROM Empleados WHERE Cedula = ?");
            eliminar.setString(1, empleado.getCedula());
            int filas_eliminadas = eliminar.executeUpdate();
            
            eliminado = filas_eliminadas > 0;
            
        } catch (Exception e) {
            
            System.out.println("error en deleteEmpleados" + e.getMessage());
            eliminado = false;
        }
        
        return eliminado;
    }

}

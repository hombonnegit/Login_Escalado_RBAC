package factory; 

import modelo.Rol;
import modelo.Permiso;
import java.util.*;

public class RolFactory {
    
    public static Rol crearPersonal() {
        List<Permiso> permisos = Arrays.asList(
            new Permiso("LECTURA", "Lectura de datos")
        );
        return new Rol("Personal", permisos);
    }
    
    public static Rol crearJefeArea() {
        List<Permiso> permisos = Arrays.asList(
            new Permiso("LECTURA", "Lectura de datos"),
            new Permiso("EDICION", "Edición de datos")
        );
        return new Rol("Jefe de Área", permisos);
    }
    
    public static Rol crearGerente() {
        List<Permiso> permisos = Arrays.asList(
            new Permiso("LECTURA", "Lectura de datos"),
            new Permiso("EDICION", "Edición de datos"),
            new Permiso("APROBACION", "Aprobación de solicitudes")
        );
        return new Rol("Gerente", permisos);
    }
    
    public static Rol crearDirector() {
        List<Permiso> permisos = Arrays.asList(
            new Permiso("LECTURA", "Lectura de datos"),
            new Permiso("EDICION", "Edición de datos"),
            new Permiso("APROBACION", "Aprobación de solicitudes"),
            new Permiso("DECISION", "Decisiones estratégicas")
        );
        return new Rol("Director", permisos);
    }
    
    public static Rol crearSupervisor() {
        List<Permiso> permisos = Arrays.asList(
            new Permiso("LECTURA", "Lectura de datos"),
            new Permiso("CONTROL", "Control de operaciones")
        );
        return new Rol("Supervisor", permisos);
    }
    
    public static Rol crearAdministrador() {
        List<Permiso> permisos = Arrays.asList(
            new Permiso("GESTION_TOTAL", "Gestión total del sistema"),
            new Permiso("LECTURA", "Lectura de datos"),
            new Permiso("EDICION", "Edición de datos"),
            new Permiso("APROBACION", "Aprobación de solicitudes"),
            new Permiso("DECISION", "Decisiones estratégicas"),
            new Permiso("CONTROL", "Control de operaciones"),
            new Permiso("GESTION_USUARIOS", "Gestión de usuarios"),
            new Permiso("GESTION_ROLES", "Gestión de roles"),
            new Permiso("VER_AUDITORIA", "Ver registros de auditoría")
        );
        return new Rol("Administrador del Sistema", permisos);
    }
    
    public static Rol crearRolPorNombre(String nombre) {
        switch (nombre) {
            case "Personal":
                return crearPersonal();
            case "Jefe de Área":
                return crearJefeArea();
            case "Gerente":
                return crearGerente();
            case "Director":
                return crearDirector();
            case "Supervisor":
                return crearSupervisor();
            case "Administrador del Sistema":
                return crearAdministrador();
            default:
                return crearPersonal();
        }
    }
}
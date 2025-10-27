package factory;

import modelo.Permiso;
import java.util.*;

public class PermisoFactory {
    
    private static final Map<String, Permiso> PERMISOS_DISPONIBLES = new HashMap<>();
    
    static {
        // Permisos básicos
        PERMISOS_DISPONIBLES.put("LECTURA", new Permiso("LECTURA", "Lectura de datos"));
        PERMISOS_DISPONIBLES.put("EDICION", new Permiso("EDICION", "Edición de datos"));
        PERMISOS_DISPONIBLES.put("APROBACION", new Permiso("APROBACION", "Aprobación de solicitudes"));
        PERMISOS_DISPONIBLES.put("DECISION", new Permiso("DECISION", "Decisiones estratégicas"));
        PERMISOS_DISPONIBLES.put("CONTROL", new Permiso("CONTROL", "Control de operaciones"));
        
        // Permisos administrativos
        PERMISOS_DISPONIBLES.put("GESTION_USUARIOS", new Permiso("GESTION_USUARIOS", "Gestión de usuarios"));
        PERMISOS_DISPONIBLES.put("GESTION_ROLES", new Permiso("GESTION_ROLES", "Gestión de roles"));
        PERMISOS_DISPONIBLES.put("VER_AUDITORIA", new Permiso("VER_AUDITORIA", "Ver auditoría"));
        PERMISOS_DISPONIBLES.put("GESTION_TOTAL", new Permiso("GESTION_TOTAL", "Gestión total"));
    }
    
    public static Permiso obtenerPermiso(String codigo) {
        return PERMISOS_DISPONIBLES.get(codigo);
    }
    
    public static List<Permiso> listarTodosLosPermisos() {
        return new ArrayList<>(PERMISOS_DISPONIBLES.values());
    }
    
    public static Permiso crearPermisoPersonalizado(String codigo, String nombre) {
        Permiso permiso = new Permiso(codigo, nombre);
        PERMISOS_DISPONIBLES.put(codigo, permiso);
        return permiso;
    }
}
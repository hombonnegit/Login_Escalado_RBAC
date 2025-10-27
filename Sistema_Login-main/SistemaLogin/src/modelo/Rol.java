package modelo;

import java.io.Serializable;
import java.util.*;

public class Rol implements Serializable {
    private static final long serialVersionUID = 2L;
    
    private String nombre;
    private List<Permiso> permisos;
    
    // Constructor con objetos Permiso
    public Rol(String nombre, List<Permiso> permisos) {
        this.nombre = nombre;
        this.permisos = new ArrayList<>(permisos);
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public List<Permiso> getPermisos() {
        return new ArrayList<>(permisos);
    }
    
    public boolean tienePermiso(String codigo) {
        for (Permiso p : permisos) {
            if (p.getCodigo().equals(codigo)) {
                return true;
            }
        }
        return false;
    }
    
    public void agregarPermiso(Permiso permiso) {
        if (!permisos.contains(permiso)) {
            permisos.add(permiso);
        }
    }
    
    public void quitarPermiso(Permiso permiso) {
        permisos.remove(permiso);
    }
    
    @Override
    public String toString() {
        return nombre;
    }
}
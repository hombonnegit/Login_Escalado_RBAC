package modelo;

import java.io.Serializable;
import java.util.*;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 2L;
    
    private String nombreUsuario;
    private String clave;
    private Rol rol;
    private List<Permiso> permisosEspeciales;
    private boolean activo;
    
    public Usuario(String nombreUsuario, String clave, Rol rol) {
        this.nombreUsuario = nombreUsuario;
        this.clave = clave;
        this.rol = rol;
        this.permisosEspeciales = new ArrayList<>();
        this.activo = true;
    }
    
    public String getNombreUsuario() {
        return nombreUsuario;
    }
    
    public Rol getRol() {
        return rol;
    }
    
    public void setRol(Rol rol) {
        this.rol = rol;
    }
    
    public List<Permiso> getPermisosEspeciales() {
        return new ArrayList<>(permisosEspeciales);
    }
    
    public void agregarPermisoEspecial(Permiso permiso) {
        if (!permisosEspeciales.contains(permiso)) {
            permisosEspeciales.add(permiso);
        }
    }
    
    public void quitarPermisoEspecial(Permiso permiso) {
        permisosEspeciales.remove(permiso);
    }
    
    // Verifica permiso en permisos especiales o en el rol
    public boolean tienePermiso(String codigo) {
        for (Permiso p : permisosEspeciales) {
            if (p.getCodigo().equals(codigo)) {
                return true;
            }
        }
        return rol != null && rol.tienePermiso(codigo);
    }
    
    public boolean validarClave(String entradaClave) {
        return clave.equals(entradaClave);
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
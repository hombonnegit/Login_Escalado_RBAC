package modelo;

import java.io.Serializable;

public class Permiso implements Serializable {
    private static final long serialVersionUID = 2L;
    
    private String codigo;
    private String nombre;
    
    public Permiso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
    
    public String getCodigo() {
        return codigo;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Permiso permiso = (Permiso) obj;
        return codigo.equals(permiso.codigo);
    }
    
    @Override
    public int hashCode() {
        return codigo.hashCode();
    }
    
    @Override
    public String toString() {
        return nombre;
    }
}
package modelo;

import java.io.Serializable;
import java.util.Date;

public class EventoAuditoria implements Serializable {
    private static final long serialVersionUID = 2L;
    
    private Date fecha;
    private String usuario;
    private String accion;
    private String detalles;
    
    public EventoAuditoria(String usuario, String accion, String detalles) {
        this.fecha = new Date();
        this.usuario = usuario;
        this.accion = accion;
        this.detalles = detalles;
    }
    
    public Date getFecha() {
        return fecha;
    }
    
    public String getUsuario() {
        return usuario;
    }
    
    public String getAccion() {
        return accion;
    }
    
    public String getDetalles() {
        return detalles;
    }
    
    @Override
    public String toString() {
        return String.format("[%tF %<tT] %s - %s: %s", fecha, usuario, accion, detalles);
    }
}
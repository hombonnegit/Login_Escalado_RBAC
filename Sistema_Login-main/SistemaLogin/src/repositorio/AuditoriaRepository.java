package repositorio;

import modelo.EventoAuditoria;
import java.util.*;

public class AuditoriaRepository extends RepositorioBase<EventoAuditoria> {
    
    public AuditoriaRepository() {
        super("auditoria.dat");
    }
    
    @Override
    public EventoAuditoria buscarPorId(String id) {
        return null;
    }
    
    @Override
    public void eliminar(String id) {
        // No se permite eliminar auditoría
    }
    
    @Override
    public void actualizar(EventoAuditoria evento) {
        // No se permite actualizar auditoría
    }
    
    public List<EventoAuditoria> buscarPorUsuario(String usuario) {
        List<EventoAuditoria> resultado = new ArrayList<>();
        for (EventoAuditoria e : lista) {
            if (e.getUsuario().equals(usuario)) {
                resultado.add(e);
            }
        }
        return resultado;
    }
}
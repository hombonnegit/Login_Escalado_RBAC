package servicio;

import modelo.EventoAuditoria;
import repositorio.AuditoriaRepository;
import java.util.List;

public class AuditoriaService {
    private AuditoriaRepository auditoriaRepo;
    
    public AuditoriaService(AuditoriaRepository auditoriaRepo) {
        this.auditoriaRepo = auditoriaRepo;
    }
    
    public void registrar(String usuario, String accion, String detalles) {
        EventoAuditoria evento = new EventoAuditoria(usuario, accion, detalles);
        auditoriaRepo.guardar(evento);
        System.out.println(evento);
    }
    
    public List<EventoAuditoria> listarTodos() {
        return auditoriaRepo.listarTodos();
    }
    
    public List<EventoAuditoria> buscarPorUsuario(String usuario) {
        return auditoriaRepo.buscarPorUsuario(usuario);
    }
}
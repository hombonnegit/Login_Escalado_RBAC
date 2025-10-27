package servicio;

import modelo.Usuario;
import repositorio.UsuarioRepository;

public class AuthService {
    private UsuarioRepository usuarioRepo;
    private AuditoriaService auditoriaService;
    
    // Constructor normal (no Singleton)
    public AuthService(UsuarioRepository usuarioRepo, AuditoriaService auditoriaService) {
        this.usuarioRepo = usuarioRepo;
        this.auditoriaService = auditoriaService;
    }
    
    public Usuario autenticar(String nombreUsuario, String clave) {
        Usuario usuario = usuarioRepo.buscarPorId(nombreUsuario);
        
        if (usuario != null && usuario.validarClave(clave) && usuario.isActivo()) {
            auditoriaService.registrar(nombreUsuario, "LOGIN_EXITOSO", "Usuario inició sesión");
            return usuario;
        }
        
        auditoriaService.registrar(nombreUsuario, "LOGIN_FALLIDO", "Intento fallido");
        return null;
    }
    
    public boolean autorizar(Usuario usuario, String permiso) {
        if (usuario == null || !usuario.isActivo()) {
            return false;
        }
        
        boolean autorizado = usuario.tienePermiso(permiso);
        
        if (autorizado) {
            auditoriaService.registrar(usuario.getNombreUsuario(), "ACCESO_PERMITIDO", 
                "Acceso a: " + permiso);
        } else {
            auditoriaService.registrar(usuario.getNombreUsuario(), "ACCESO_DENEGADO", 
                "Acceso denegado a: " + permiso);
        }
        
        return autorizado;
    }
    
    public String obtenerMensajeAutorizacion(Usuario usuario) {
        String rol = usuario.getRol().getNombre();
        switch (rol) {
            case "Administrador del Sistema": return "Acceso total";
            case "Director": return "Acceso a decisiones estratégicas";
            case "Gerente": return "Acceso a informes y aprobaciones";
            case "Supervisor": return "Acceso a control de operaciones";
            case "Jefe de Área": return "Acceso a edición de datos";
            case "Personal": return "Acceso solo lectura";
            default: return "Rol desconocido";
        }
    }
}
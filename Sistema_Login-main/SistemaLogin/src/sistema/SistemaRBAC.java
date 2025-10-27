package sistema;

import modelo.*;
import servicio.*;
import repositorio.*;
import factory.RolFactory;

public class SistemaRBAC {
    private static SistemaRBAC instancia;
    private AuthService authService;
    private UserService userService;
    private RolService rolService;
    private AuditoriaService auditoriaService;
    
    private SistemaRBAC() {
        // Crear repositorios
        UsuarioRepository usuarioRepo = new UsuarioRepository();
        RolRepository rolRepo = new RolRepository();
        AuditoriaRepository auditoriaRepo = new AuditoriaRepository();
        
        // Crear servicios
        this.auditoriaService = new AuditoriaService(auditoriaRepo);
        this.authService = new AuthService(usuarioRepo, auditoriaService);
        this.userService = new UserService(usuarioRepo, auditoriaService);
        this.rolService = new RolService(rolRepo, auditoriaService);
        
        inicializarRolesPredefinidos();
    }
    
    public static SistemaRBAC getInstancia() {
        if (instancia == null) {
            instancia = new SistemaRBAC();
        }
        return instancia;
    }
    
    private void inicializarRolesPredefinidos() {
        if (rolService.buscarRol("Personal") == null) {
            rolService.crearRol(RolFactory.crearPersonal());
            rolService.crearRol(RolFactory.crearJefeArea());
            rolService.crearRol(RolFactory.crearGerente());
            rolService.crearRol(RolFactory.crearDirector());
            rolService.crearRol(RolFactory.crearSupervisor());
            rolService.crearRol(RolFactory.crearAdministrador());
        }
    }
    
    // Métodos delegados
    public Usuario autenticar(String nombreUsuario, String clave) {
        return authService.autenticar(nombreUsuario, clave);
    }
    
    public boolean autorizar(Usuario usuario, String permiso) {
        return authService.autorizar(usuario, permiso);
    }
    
    public String obtenerMensajeAutorizacion(Usuario usuario) {
        return authService.obtenerMensajeAutorizacion(usuario);
    }
    
    public void registrarUsuario(Usuario usuario) {
        userService.crearUsuario(usuario);
    }
    
    public Usuario buscarUsuario(String nombreUsuario) {
        return userService.buscarUsuario(nombreUsuario);
    }
    
    // Acceso a servicios completos
    public AuthService getAuthService() {
        return authService;
    }
    
    public UserService getUserService() {
        return userService;
    }
    
    public RolService getRolService() {
        return rolService;
    }
    
    public AuditoriaService getAuditoriaService() {
        return auditoriaService;
    }
}
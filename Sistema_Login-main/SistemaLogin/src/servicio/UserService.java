package servicio;

import modelo.Usuario;
import modelo.Rol;
import modelo.Permiso;
import repositorio.UsuarioRepository;
import java.util.List;

public class UserService {
    private UsuarioRepository usuarioRepo;
    private AuditoriaService auditoriaService;
    
    public UserService(UsuarioRepository usuarioRepo, AuditoriaService auditoriaService) {
        this.usuarioRepo = usuarioRepo;
        this.auditoriaService = auditoriaService;
    }
    
    public void crearUsuario(Usuario usuario) {
        usuarioRepo.guardar(usuario);
        auditoriaService.registrar("SISTEMA", "CREAR_USUARIO", 
            "Usuario creado: " + usuario.getNombreUsuario());
    }
    
    public Usuario buscarUsuario(String nombreUsuario) {
        return usuarioRepo.buscarPorId(nombreUsuario);
    }
    
    public List<Usuario> listarUsuarios() {
        return usuarioRepo.listarTodos();
    }
    
    public void actualizarUsuario(Usuario usuario) {
        usuarioRepo.actualizar(usuario);
        auditoriaService.registrar("SISTEMA", "ACTUALIZAR_USUARIO", 
            "Usuario actualizado: " + usuario.getNombreUsuario());
    }
    
    public void eliminarUsuario(String nombreUsuario) {
        usuarioRepo.eliminar(nombreUsuario);
        auditoriaService.registrar("SISTEMA", "ELIMINAR_USUARIO", 
            "Usuario eliminado: " + nombreUsuario);
    }
    
    public void asignarRol(String nombreUsuario, Rol rol) {
        Usuario usuario = usuarioRepo.buscarPorId(nombreUsuario);
        if (usuario != null) {
            usuario.setRol(rol);
            usuarioRepo.actualizar(usuario);
            auditoriaService.registrar("SISTEMA", "ASIGNAR_ROL", 
                "Rol '" + rol.getNombre() + "' asignado a " + nombreUsuario);
        }
    }
    
    public void agregarPermisoEspecial(String nombreUsuario, Permiso permiso) {
        Usuario usuario = usuarioRepo.buscarPorId(nombreUsuario);
        if (usuario != null) {
            usuario.agregarPermisoEspecial(permiso);
            usuarioRepo.actualizar(usuario);
            auditoriaService.registrar("SISTEMA", "AGREGAR_PERMISO", 
                "Permiso agregado a " + nombreUsuario);
        }
    }
    
    public void quitarPermisoEspecial(String nombreUsuario, Permiso permiso) {
        Usuario usuario = usuarioRepo.buscarPorId(nombreUsuario);
        if (usuario != null) {
            usuario.quitarPermisoEspecial(permiso);
            usuarioRepo.actualizar(usuario);
            auditoriaService.registrar("SISTEMA", "QUITAR_PERMISO", 
                "Permiso quitado de " + nombreUsuario);
        }
    }
    
    public void activarUsuario(String nombreUsuario) {
        Usuario usuario = usuarioRepo.buscarPorId(nombreUsuario);
        if (usuario != null) {
            usuario.setActivo(true);
            usuarioRepo.actualizar(usuario);
            auditoriaService.registrar("SISTEMA", "ACTIVAR_USUARIO", 
                "Usuario activado: " + nombreUsuario);
        }
    }
    
    public void desactivarUsuario(String nombreUsuario) {
        Usuario usuario = usuarioRepo.buscarPorId(nombreUsuario);
        if (usuario != null) {
            usuario.setActivo(false);
            usuarioRepo.actualizar(usuario);
            auditoriaService.registrar("SISTEMA", "DESACTIVAR_USUARIO", 
                "Usuario desactivado: " + nombreUsuario);
        }
    }
}
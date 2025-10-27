package servicio;

import modelo.Rol;
import modelo.Permiso;
import repositorio.RolRepository;
import java.util.List;

public class RolService {
    private RolRepository rolRepo;
    private AuditoriaService auditoriaService;
    
    public RolService(RolRepository rolRepo, AuditoriaService auditoriaService) {
        this.rolRepo = rolRepo;
        this.auditoriaService = auditoriaService;
    }
    
    public void crearRol(Rol rol) {
        rolRepo.guardar(rol);
        auditoriaService.registrar("SISTEMA", "CREAR_ROL", "Rol creado: " + rol.getNombre());
    }
    
    public Rol buscarRol(String nombre) {
        return rolRepo.buscarPorId(nombre);
    }
    
    public List<Rol> listarRoles() {
        return rolRepo.listarTodos();
    }
    
    public void actualizarRol(Rol rol) {
        rolRepo.actualizar(rol);
        auditoriaService.registrar("SISTEMA", "ACTUALIZAR_ROL", "Rol actualizado: " + rol.getNombre());
    }
    
    public void eliminarRol(String nombre) {
        rolRepo.eliminar(nombre);
        auditoriaService.registrar("SISTEMA", "ELIMINAR_ROL", "Rol eliminado: " + nombre);
    }
    
    public void agregarPermiso(String nombreRol, Permiso permiso) {
        Rol rol = rolRepo.buscarPorId(nombreRol);
        if (rol != null) {
            rol.agregarPermiso(permiso);
            rolRepo.actualizar(rol);
            auditoriaService.registrar("SISTEMA", "AGREGAR_PERMISO_ROL", 
                "Permiso agregado al rol " + nombreRol);
        }
    }
    
    public void quitarPermiso(String nombreRol, Permiso permiso) {
        Rol rol = rolRepo.buscarPorId(nombreRol);
        if (rol != null) {
            rol.quitarPermiso(permiso);
            rolRepo.actualizar(rol);
            auditoriaService.registrar("SISTEMA", "QUITAR_PERMISO_ROL", 
                "Permiso quitado del rol " + nombreRol);
        }
    }
}
package repositorio;

import modelo.Rol;

public class RolRepository extends RepositorioBase<Rol> {
    
    public RolRepository() {
        super("roles.dat");
    }
    
    @Override
    public Rol buscarPorId(String nombre) {
        for (Rol r : lista) {
            if (r.getNombre().equals(nombre)) {
                return r;
            }
        }
        return null;
    }
    
    @Override
    public void eliminar(String nombre) {
        lista.removeIf(r -> r.getNombre().equals(nombre));
        guardarDatos();
    }
    
    @Override
    public void actualizar(Rol rol) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getNombre().equals(rol.getNombre())) {
                lista.set(i, rol);
                guardarDatos();
                return;
            }
        }
    }
}
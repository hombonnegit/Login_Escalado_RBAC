package repositorio;

import modelo.Usuario;

public class UsuarioRepository extends RepositorioBase<Usuario> {
    
    public UsuarioRepository() {
        super("usuarios.dat");
    }
    
    @Override
    public Usuario buscarPorId(String nombreUsuario) {
        for (Usuario u : lista) {
            if (u.getNombreUsuario().equals(nombreUsuario)) {
                return u;
            }
        }
        return null;
    }
    
    @Override
    public void eliminar(String nombreUsuario) {
        lista.removeIf(u -> u.getNombreUsuario().equals(nombreUsuario));
        guardarDatos();
    }
    
    @Override
    public void actualizar(Usuario usuario) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getNombreUsuario().equals(usuario.getNombreUsuario())) {
                lista.set(i, usuario);
                guardarDatos();
                return;
            }
        }
    }
}
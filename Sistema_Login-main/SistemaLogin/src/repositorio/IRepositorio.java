package repositorio;

import java.util.List;

public interface IRepositorio<T> {
    void guardar(T objeto);
    T buscarPorId(String id);
    List<T> listarTodos();
    void eliminar(String id);
    void actualizar(T objeto);
}
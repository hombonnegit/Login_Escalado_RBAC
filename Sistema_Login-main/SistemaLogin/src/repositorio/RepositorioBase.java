package repositorio;

import java.io.*;
import java.util.*;

public abstract class RepositorioBase<T> implements IRepositorio<T> {
    protected List<T> lista;
    protected String archivo;
    
    public RepositorioBase(String archivo) {
        this.archivo = archivo;
        this.lista = new ArrayList<>();
        cargarDatos();
    }
    
    @Override
    public void guardar(T objeto) {
        lista.add(objeto);
        guardarDatos();
    }
    
    @Override
    public List<T> listarTodos() {
        return new ArrayList<>(lista);
    }
    
    protected void guardarDatos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(lista);
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    protected void cargarDatos() {
        File f = new File(archivo);
        if (!f.exists()) return;
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            lista = (List<T>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
    }
}
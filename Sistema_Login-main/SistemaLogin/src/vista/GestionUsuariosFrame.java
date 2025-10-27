package vista;

import modelo.*;
import sistema.SistemaRBAC;
import factory.RolFactory;
import factory.PermisoFactory;
import javax.swing.*;
import java.awt.*;
import java.util.List;


public class GestionUsuariosFrame extends JFrame {
    private Usuario usuarioActual;
    private DefaultListModel<String> listaModel;
    private JList<String> listaUsuarios;
    
    public GestionUsuariosFrame(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;
        setTitle("Gestión de Usuarios");
        setSize(700, 500);
        setLocationRelativeTo(null);
        
        listaModel = new DefaultListModel<>();
        listaUsuarios = new JList<>(listaModel);
        JScrollPane scrollPane = new JScrollPane(listaUsuarios);
        
        // Panel de botones principales
        JPanel panelBotones1 = new JPanel(new GridLayout(4, 1, 5, 5));
        JButton verDetallesBtn = new JButton("Ver Detalles");
        JButton activarBtn = new JButton("Activar Usuario");
        JButton desactivarBtn = new JButton("Desactivar Usuario");
        JButton eliminarBtn = new JButton("Eliminar Usuario");
        
        panelBotones1.add(verDetallesBtn);
        panelBotones1.add(activarBtn);
        panelBotones1.add(desactivarBtn);
        panelBotones1.add(eliminarBtn);
        
        // Panel de botones de gestión
        JPanel panelBotones2 = new JPanel(new GridLayout(4, 1, 5, 5));
        JButton cambiarRolBtn = new JButton("Cambiar Rol");
        JButton agregarPermisoBtn = new JButton("Agregar Permiso Especial");
        JButton quitarPermisoBtn = new JButton("Quitar Permiso Especial");
        JButton actualizarBtn = new JButton("Actualizar Lista");
        
        panelBotones2.add(cambiarRolBtn);
        panelBotones2.add(agregarPermisoBtn);
        panelBotones2.add(quitarPermisoBtn);
        panelBotones2.add(actualizarBtn);
        
        // Panel inferior
        JPanel panelInferior = new JPanel();
        JButton cerrarBtn = new JButton("Cerrar");
        panelInferior.add(cerrarBtn);
        
        // Panel lateral combinado
        JPanel panelLateral = new JPanel(new GridLayout(2, 1, 5, 5));
        panelLateral.add(panelBotones1);
        panelLateral.add(panelBotones2);
        
        setLayout(new BorderLayout(10, 10));
        add(new JLabel("Lista de Usuarios", SwingConstants.CENTER), BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelLateral, BorderLayout.EAST);
        add(panelInferior, BorderLayout.SOUTH);
        
        cargarUsuarios();
        
        // Ver detalles completos del usuario
        verDetallesBtn.addActionListener(e -> {
            String seleccion = listaUsuarios.getSelectedValue();
            if (seleccion != null) {
                String nombreUsuario = seleccion.split(" - ")[0];
                Usuario usuario = SistemaRBAC.getInstancia().buscarUsuario(nombreUsuario);
                if (usuario != null) {
                    new DetallesUsuarioFrame(usuarioActual, usuario).setVisible(true);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario");
            }
        });
        
        // Activar usuario
        activarBtn.addActionListener(e -> {
            String seleccion = listaUsuarios.getSelectedValue();
            if (seleccion != null) {
                String nombreUsuario = seleccion.split(" - ")[0];
                SistemaRBAC.getInstancia().getUserService().activarUsuario(nombreUsuario);
                JOptionPane.showMessageDialog(this, "Usuario activado");
                cargarUsuarios();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario");
            }
        });
        
        // Desactivar usuario
        desactivarBtn.addActionListener(e -> {
            String seleccion = listaUsuarios.getSelectedValue();
            if (seleccion != null) {
                String nombreUsuario = seleccion.split(" - ")[0];
                SistemaRBAC.getInstancia().getUserService().desactivarUsuario(nombreUsuario);
                JOptionPane.showMessageDialog(this, "Usuario desactivado");
                cargarUsuarios();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario");
            }
        });
        
        // Eliminar usuario
        eliminarBtn.addActionListener(e -> {
            String seleccion = listaUsuarios.getSelectedValue();
            if (seleccion != null) {
                String nombreUsuario = seleccion.split(" - ")[0];
                int confirm = JOptionPane.showConfirmDialog(this, 
                    "¿Eliminar usuario " + nombreUsuario + "?", 
                    "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    SistemaRBAC.getInstancia().getUserService().eliminarUsuario(nombreUsuario);
                    JOptionPane.showMessageDialog(this, "Usuario eliminado");
                    cargarUsuarios();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario");
            }
        });
        
        // Cambiar rol
        cambiarRolBtn.addActionListener(e -> {
            String seleccion = listaUsuarios.getSelectedValue();
            if (seleccion != null) {
                String nombreUsuario = seleccion.split(" - ")[0];
                
                String[] rolesDisponibles = {
                    "Personal", "Jefe de Área", "Gerente", 
                    "Director", "Supervisor", "Administrador del Sistema"
                };
                
                String rolSeleccionado = (String) JOptionPane.showInputDialog(
                    this, "Seleccione nuevo rol:", "Cambiar Rol",
                    JOptionPane.QUESTION_MESSAGE, null, rolesDisponibles, rolesDisponibles[0]);
                
                if (rolSeleccionado != null) {
                    Rol nuevoRol = RolFactory.crearRolPorNombre(rolSeleccionado);
                    SistemaRBAC.getInstancia().getUserService().asignarRol(nombreUsuario, nuevoRol);
                    JOptionPane.showMessageDialog(this, "Rol cambiado exitosamente");
                    cargarUsuarios();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario");
            }
        });
        
        // Agregar permiso especial
        agregarPermisoBtn.addActionListener(e -> {
            String seleccion = listaUsuarios.getSelectedValue();
            if (seleccion != null) {
                String nombreUsuario = seleccion.split(" - ")[0];
                
                List<Permiso> permisosDisponibles = PermisoFactory.listarTodosLosPermisos();
                Object[] opciones = permisosDisponibles.toArray();
                
                Permiso permisoSeleccionado = (Permiso) JOptionPane.showInputDialog(
                    this, "Seleccione permiso especial:", "Agregar Permiso",
                    JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
                
                if (permisoSeleccionado != null) {
                    SistemaRBAC.getInstancia().getUserService()
                        .agregarPermisoEspecial(nombreUsuario, permisoSeleccionado);
                    JOptionPane.showMessageDialog(this, "Permiso especial agregado");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario");
            }
        });
        
        // Quitar permiso especial
        quitarPermisoBtn.addActionListener(e -> {
            String seleccion = listaUsuarios.getSelectedValue();
            if (seleccion != null) {
                String nombreUsuario = seleccion.split(" - ")[0];
                Usuario usuario = SistemaRBAC.getInstancia().buscarUsuario(nombreUsuario);
                
                if (usuario != null && !usuario.getPermisosEspeciales().isEmpty()) {
                    Object[] opciones = usuario.getPermisosEspeciales().toArray();
                    
                    Permiso permisoSeleccionado = (Permiso) JOptionPane.showInputDialog(
                        this, "Seleccione permiso a quitar:", "Quitar Permiso",
                        JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
                    
                    if (permisoSeleccionado != null) {
                        SistemaRBAC.getInstancia().getUserService()
                            .quitarPermisoEspecial(nombreUsuario, permisoSeleccionado);
                        JOptionPane.showMessageDialog(this, "Permiso especial quitado");
                    }
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "El usuario no tiene permisos especiales");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario");
            }
        });
        
        actualizarBtn.addActionListener(e -> cargarUsuarios());
        cerrarBtn.addActionListener(e -> dispose());
    }
    
    private void cargarUsuarios() {
        listaModel.clear();
        List<Usuario> usuarios = SistemaRBAC.getInstancia().getUserService().listarUsuarios();
        for (Usuario u : usuarios) {
            String estado = u.isActivo() ? "✓ ACTIVO" : "✗ INACTIVO";
            String permisosExtra = u.getPermisosEspeciales().isEmpty() ? "" : " [+Permisos]";
            listaModel.addElement(u.getNombreUsuario() + " - " + u.getRol().getNombre() + 
                                  " - " + estado + permisosExtra);

    }
}

 @Override
    public void setVisible(boolean visible) {
        if (visible) {
            cargarUsuarios();
        }
        super.setVisible(visible);
    }
}
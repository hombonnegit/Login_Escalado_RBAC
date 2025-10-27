package vista;

import modelo.*;
import sistema.SistemaRBAC;
import factory.PermisoFactory;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GestionRolesFrame extends JFrame {
    private Usuario usuarioActual;
    private DefaultListModel<String> listaModel;
    private JList<String> listaRoles;
    
    public GestionRolesFrame(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;
        setTitle("Gestión de Roles");
        setSize(600, 400);
        setLocationRelativeTo(null);
        
        listaModel = new DefaultListModel<>();
        listaRoles = new JList<>(listaModel);
        JScrollPane scrollPane = new JScrollPane(listaRoles);
        
        JButton crearRolBtn = new JButton("Crear Nuevo Rol");
        JButton verPermisosBtn = new JButton("Ver Permisos");
        JButton agregarPermisoBtn = new JButton("Agregar Permiso");
        JButton quitarPermisoBtn = new JButton("Quitar Permiso");
        JButton eliminarRolBtn = new JButton("Eliminar Rol");
        JButton actualizarBtn = new JButton("Actualizar Lista");
        JButton cerrarBtn = new JButton("Cerrar");
        
        JPanel panelBotones = new JPanel(new GridLayout(7, 1, 5, 5));
        panelBotones.add(crearRolBtn);
        panelBotones.add(verPermisosBtn);
        panelBotones.add(agregarPermisoBtn);
        panelBotones.add(quitarPermisoBtn);
        panelBotones.add(eliminarRolBtn);
        panelBotones.add(actualizarBtn);
        panelBotones.add(cerrarBtn);
        
        setLayout(new BorderLayout(10, 10));
        add(new JLabel("Lista de Roles", SwingConstants.CENTER), BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.EAST);
        
        cargarRoles();
        
        // Crear nuevo rol
        crearRolBtn.addActionListener(e -> {
            new CrearRolFrame(usuarioActual).setVisible(true);
        });
        
        // Ver permisos
        verPermisosBtn.addActionListener(e -> {
            String seleccion = listaRoles.getSelectedValue();
            if (seleccion != null) {
                Rol rol = SistemaRBAC.getInstancia().getRolService().buscarRol(seleccion);
                if (rol != null) {
                    StringBuilder permisos = new StringBuilder("Permisos del rol " + rol.getNombre() + ":\n\n");
                    for (Permiso p : rol.getPermisos()) {
                        permisos.append("✓ ").append(p.getNombre()).append("\n");
                    }
                    JOptionPane.showMessageDialog(this, permisos.toString());
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un rol");
            }
        });
        
        // Agregar permiso
        agregarPermisoBtn.addActionListener(e -> {
            String seleccion = listaRoles.getSelectedValue();
            if (seleccion != null) {
                List<Permiso> permisosDisponibles = PermisoFactory.listarTodosLosPermisos();
                Object[] opciones = permisosDisponibles.toArray();
                Permiso permisoSeleccionado = (Permiso) JOptionPane.showInputDialog(
                    this, "Seleccione permiso:", "Agregar Permiso",
                    JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
                
                if (permisoSeleccionado != null) {
                    SistemaRBAC.getInstancia().getRolService().agregarPermiso(seleccion, permisoSeleccionado);
                    JOptionPane.showMessageDialog(this, "Permiso agregado");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un rol");
            }
        });
        
        // Quitar permiso
        quitarPermisoBtn.addActionListener(e -> {
            String seleccion = listaRoles.getSelectedValue();
            if (seleccion != null) {
                Rol rol = SistemaRBAC.getInstancia().getRolService().buscarRol(seleccion);
                if (rol != null && !rol.getPermisos().isEmpty()) {
                    Object[] opciones = rol.getPermisos().toArray();
                    Permiso permisoSeleccionado = (Permiso) JOptionPane.showInputDialog(
                        this, "Seleccione permiso a quitar:", "Quitar Permiso",
                        JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
                    
                    if (permisoSeleccionado != null) {
                        SistemaRBAC.getInstancia().getRolService().quitarPermiso(seleccion, permisoSeleccionado);
                        JOptionPane.showMessageDialog(this, "Permiso quitado");
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "El rol no tiene permisos");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un rol");
            }
        });
        
        // Eliminar rol
        eliminarRolBtn.addActionListener(e -> {
            String seleccion = listaRoles.getSelectedValue();
            if (seleccion != null) {
                int confirm = JOptionPane.showConfirmDialog(this, 
                    "¿Eliminar el rol " + seleccion + "?", 
                    "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    SistemaRBAC.getInstancia().getRolService().eliminarRol(seleccion);
                    JOptionPane.showMessageDialog(this, "Rol eliminado");
                    cargarRoles();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un rol");
            }
        });
        
        actualizarBtn.addActionListener(e -> cargarRoles());
        cerrarBtn.addActionListener(e -> dispose());
    }
    
    private void cargarRoles() {
        listaModel.clear();
        List<Rol> roles = SistemaRBAC.getInstancia().getRolService().listarRoles();
        for (Rol r : roles) {
            listaModel.addElement(r.getNombre());
        }
    }
}
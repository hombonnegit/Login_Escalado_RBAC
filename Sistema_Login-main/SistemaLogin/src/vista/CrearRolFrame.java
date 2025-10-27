package vista;

import modelo.*;
import sistema.SistemaRBAC;
import factory.PermisoFactory;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class CrearRolFrame extends JFrame {
    private Usuario usuarioActual;
    private JTextField nombreRolField;
    private JList<Permiso> listaPermisos;
    private DefaultListModel<Permiso> permisosModel;
    
    public CrearRolFrame(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;
        setTitle("Crear Nuevo Rol");
        setSize(500, 500);
        setLocationRelativeTo(null);
        
        // Panel superior - nombre del rol
        JPanel panelNombre = new JPanel(new BorderLayout(5, 5));
        panelNombre.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelNombre.add(new JLabel("Nombre del Rol:"), BorderLayout.WEST);
        nombreRolField = new JTextField();
        panelNombre.add(nombreRolField, BorderLayout.CENTER);
        
        // Panel central - selección de permisos
        JPanel panelPermisos = new JPanel(new BorderLayout(5, 5));
        panelPermisos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelPermisos.add(new JLabel("Seleccione permisos (Ctrl+Click para múltiples):"), 
                          BorderLayout.NORTH);
        
        permisosModel = new DefaultListModel<>();
        List<Permiso> permisosDisponibles = PermisoFactory.listarTodosLosPermisos();
        for (Permiso p : permisosDisponibles) {
            permisosModel.addElement(p);
        }
        
        listaPermisos = new JList<>(permisosModel);
        listaPermisos.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane scrollPane = new JScrollPane(listaPermisos);
        panelPermisos.add(scrollPane, BorderLayout.CENTER);
        
        // Panel inferior - botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        JButton crearBtn = new JButton("Crear Rol");
        JButton cancelarBtn = new JButton("Cancelar");
        panelBotones.add(crearBtn);
        panelBotones.add(cancelarBtn);
        
        setLayout(new BorderLayout());
        add(panelNombre, BorderLayout.NORTH);
        add(panelPermisos, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
        
        // Crear rol
        crearBtn.addActionListener(e -> {
            String nombreRol = nombreRolField.getText().trim();
            
            if (nombreRol.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un nombre para el rol");
                return;
            }
            
            List<Permiso> permisosSeleccionados = listaPermisos.getSelectedValuesList();
            
            if (permisosSeleccionados.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Seleccione al menos un permiso");
                return;
            }
            
            // Verificar si el rol ya existe
            if (SistemaRBAC.getInstancia().getRolService().buscarRol(nombreRol) != null) {
                JOptionPane.showMessageDialog(this, 
                    "Ya existe un rol con ese nombre");
                return;
            }
            
            // Crear el nuevo rol
            Rol nuevoRol = new Rol(nombreRol, new ArrayList<>(permisosSeleccionados));
            SistemaRBAC.getInstancia().getRolService().crearRol(nuevoRol);
            
            JOptionPane.showMessageDialog(this, 
                "Rol '" + nombreRol + "' creado exitosamente con " + 
                permisosSeleccionados.size() + " permisos");
            
            dispose();
        });
        
        cancelarBtn.addActionListener(e -> dispose());
    }
}
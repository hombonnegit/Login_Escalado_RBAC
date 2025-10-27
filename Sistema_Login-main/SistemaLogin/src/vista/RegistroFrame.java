package vista;

import modelo.*;
import sistema.SistemaRBAC;
import factory.RolFactory;
import javax.swing.*;
import java.awt.GridLayout;

public class RegistroFrame extends JFrame {
    public RegistroFrame() {
        setTitle("Registro de Usuario");
        setSize(300, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextField usuarioField = new JTextField();
        JPasswordField claveField = new JPasswordField();
        JComboBox<String> rolBox = new JComboBox<>(new String[]{
            "Personal", "Jefe de Área", "Gerente", "Director", "Supervisor", "Administrador del Sistema"
        });
        JButton registrarBtn = new JButton("Registrar");

        setLayout(new GridLayout(7, 1));
        add(new JLabel("Nuevo Usuario:"));
        add(usuarioField);
        add(new JLabel("Clave:"));
        add(claveField);
        add(new JLabel("Rol:"));
        add(rolBox);
        add(registrarBtn);

        registrarBtn.addActionListener(e -> {
            String nombre = usuarioField.getText().trim();
            String clave = new String(claveField.getPassword());
            String rolNombre = (String) rolBox.getSelectedItem();

            if (nombre.isEmpty() || clave.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos");
                return;
            }

            // Verificar si el usuario ya existe
            if (SistemaRBAC.getInstancia().buscarUsuario(nombre) != null) {
                JOptionPane.showMessageDialog(this, "El usuario ya existe");
                return;
            }

            // Crear rol usando Factory
            Rol rol = RolFactory.crearRolPorNombre(rolNombre);
            
            // Crear usuario
            Usuario usuario = new Usuario(nombre, clave, rol);
            
            // Registrar en el sistema RBAC
            SistemaRBAC.getInstancia().registrarUsuario(usuario);
            
            JOptionPane.showMessageDialog(this, "Usuario registrado con éxito");
            new LoginFrame().setVisible(true);
            dispose();
        });
    }
}
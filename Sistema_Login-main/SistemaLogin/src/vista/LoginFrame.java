package vista;

import modelo.*;
import sistema.SistemaRBAC;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    public LoginFrame() {
        setTitle("Inicio de Sesión");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextField usuarioField = new JTextField();
        JPasswordField claveField = new JPasswordField();
        JButton loginBtn = new JButton("Ingresar");
        JButton registrarBtn = new JButton("Registrar");

        setLayout(new GridLayout(5, 1));
        add(new JLabel("Usuario:"));
        add(usuarioField);
        add(new JLabel("Clave:"));
        add(claveField);
        add(loginBtn);
        add(registrarBtn);

        loginBtn.addActionListener(e -> {
            String usuario = usuarioField.getText();
            String clave = new String(claveField.getPassword());
            
            Usuario u = SistemaRBAC.getInstancia().autenticar(usuario, clave);
            
            if (u != null) {
                JOptionPane.showMessageDialog(this, 
                    SistemaRBAC.getInstancia().obtenerMensajeAutorizacion(u));
                new PanelAutorizacion(u).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Acceso denegado.");
            }
        });

        registrarBtn.addActionListener(e -> {
            new RegistroFrame().setVisible(true);
            dispose();
        });
    }
}
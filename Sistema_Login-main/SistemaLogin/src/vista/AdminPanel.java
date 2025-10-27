package vista;

import modelo.Usuario;
import javax.swing.*;
import java.awt.*;

public class AdminPanel extends JFrame {
    private Usuario usuario;
    
    public AdminPanel(Usuario usuario) {
        this.usuario = usuario;
        setTitle("Panel de Administración");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        JLabel titulo = new JLabel("Panel de Administración", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        
        JButton gestionUsuariosBtn = new JButton("Gestión de Usuarios");
        JButton gestionRolesBtn = new JButton("Gestión de Roles");
        JButton verAuditoriaBtn = new JButton("Ver Auditoría");
        JButton volverBtn = new JButton("Volver");
        
        setLayout(new GridLayout(6, 1, 10, 10));
        add(titulo);
        add(gestionUsuariosBtn);
        add(gestionRolesBtn);
        add(verAuditoriaBtn);
        add(volverBtn);
        
        gestionUsuariosBtn.addActionListener(e -> {
            new GestionUsuariosFrame(usuario).setVisible(true);
        });
        
        gestionRolesBtn.addActionListener(e -> {
            new GestionRolesFrame(usuario).setVisible(true);
        });
        
        verAuditoriaBtn.addActionListener(e -> {
            new AuditoriaFrame(usuario).setVisible(true);
        });
        
        volverBtn.addActionListener(e -> {
            new PanelAutorizacion(usuario).setVisible(true);
            dispose();
        });
    }
}
package vista;

import modelo.*;
import sistema.SistemaRBAC;
import javax.swing.*;
import java.awt.*;

public class PanelAutorizacion extends JFrame {
    private Usuario usuario;
    
    public PanelAutorizacion(Usuario usuario) {
        this.usuario = usuario;
        setTitle("Panel de Usuario");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel bienvenida = new JLabel("Bienvenido, " + usuario.getNombreUsuario());
        JLabel rol = new JLabel("Rol: " + usuario.getRol().getNombre());
        JLabel acceso = new JLabel(SistemaRBAC.getInstancia().obtenerMensajeAutorizacion(usuario));
        
        JButton cerrarSesionBtn = new JButton("Cerrar sesión");
        JButton adminBtn = new JButton("Panel Administración");
        JButton auditoriaBtn = new JButton("Ver Auditoría");

        setLayout(new GridLayout(6, 1));
        add(bienvenida);
        add(rol);
        add(acceso);
        
        // Mostrar botón admin solo si tiene permiso
        if (usuario.tienePermiso("GESTION_TOTAL") || usuario.tienePermiso("GESTION_USUARIOS")) {
            add(adminBtn);
        }
        
        // Mostrar botón auditoría solo si tiene permiso
        if (usuario.tienePermiso("VER_AUDITORIA") || usuario.tienePermiso("GESTION_TOTAL")) {
            add(auditoriaBtn);
        }
        
        add(cerrarSesionBtn);

        cerrarSesionBtn.addActionListener(e -> {
            SistemaRBAC.getInstancia().getAuditoriaService().registrar(
                usuario.getNombreUsuario(), "LOGOUT", "Usuario cerró sesión");
            JOptionPane.showMessageDialog(this, "Sesión cerrada.");
            new LoginFrame().setVisible(true);
            dispose();
        });
        
        adminBtn.addActionListener(e -> {
            new AdminPanel(usuario).setVisible(true);
            dispose();
        });
        
        auditoriaBtn.addActionListener(e -> {
            new AuditoriaFrame(usuario).setVisible(true);
        });
    }
}
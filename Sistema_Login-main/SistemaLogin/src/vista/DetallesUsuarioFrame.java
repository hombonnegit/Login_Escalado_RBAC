package vista;

import modelo.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DetallesUsuarioFrame extends JFrame {
    
    public DetallesUsuarioFrame(Usuario usuarioActual, Usuario usuarioMostrado) {
        setTitle("Detalles: " + usuarioMostrado.getNombreUsuario());
        setSize(400, 500);
        setLocationRelativeTo(null);
        
        JTextArea areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        StringBuilder info = new StringBuilder();
        info.append("\n  INFORMACIÓN DEL USUARIO\n");
        info.append("  ══════════════════════════\n\n");
        info.append("  Usuario: ").append(usuarioMostrado.getNombreUsuario()).append("\n");
        info.append("  Rol: ").append(usuarioMostrado.getRol().getNombre()).append("\n");
        info.append("  Estado: ").append(usuarioMostrado.isActivo() ? "ACTIVO" : "INACTIVO").append("\n\n");
        
        info.append("  PERMISOS DEL ROL:\n");
        List<Permiso> permisosRol = usuarioMostrado.getRol().getPermisos();
        if (permisosRol.isEmpty()) {
            info.append("    - Sin permisos\n");
        } else {
            for (Permiso p : permisosRol) {
                info.append("    ✓ ").append(p.getNombre()).append("\n");
            }
        }
        
        info.append("\n  PERMISOS ESPECIALES:\n");
        List<Permiso> permisosEsp = usuarioMostrado.getPermisosEspeciales();
        if (permisosEsp.isEmpty()) {
            info.append("    - Sin permisos especiales\n");
        } else {
            for (Permiso p : permisosEsp) {
                info.append("    ★ ").append(p.getNombre()).append("\n");
            }
        }
        
        areaTexto.setText(info.toString());
        
        JScrollPane scroll = new JScrollPane(areaTexto);
        JButton cerrarBtn = new JButton("Cerrar");
        cerrarBtn.addActionListener(e -> dispose());
        
        setLayout(new BorderLayout());
        add(scroll, BorderLayout.CENTER);
        
        JPanel panelBtn = new JPanel();
        panelBtn.add(cerrarBtn);
        add(panelBtn, BorderLayout.SOUTH);
    }
}
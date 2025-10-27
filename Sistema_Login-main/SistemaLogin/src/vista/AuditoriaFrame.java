package vista;

import modelo.*;
import sistema.SistemaRBAC;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AuditoriaFrame extends JFrame {
    private DefaultListModel<String> listaModel;
    private JList<String> listaAuditoria;
    
    public AuditoriaFrame(Usuario usuarioActual) {
        setTitle("Auditoría del Sistema");
        setSize(700, 400);
        setLocationRelativeTo(null);
        
        listaModel = new DefaultListModel<>();
        listaAuditoria = new JList<>(listaModel);
        JScrollPane scrollPane = new JScrollPane(listaAuditoria);
        
        JButton actualizarBtn = new JButton("Actualizar");
        JButton filtrarBtn = new JButton("Filtrar por Usuario");
        JButton verTodosBtn = new JButton("Ver Todos");
        JButton cerrarBtn = new JButton("Cerrar");
        
        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 5, 5));
        panelBotones.add(actualizarBtn);
        panelBotones.add(filtrarBtn);
        panelBotones.add(verTodosBtn);
        panelBotones.add(cerrarBtn);
        
        setLayout(new BorderLayout());
        add(new JLabel("Registro de Auditoría"), BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.EAST);
        
        cargarAuditoria();
        
        actualizarBtn.addActionListener(e -> cargarAuditoria());
        
        filtrarBtn.addActionListener(e -> {
            String usuario = JOptionPane.showInputDialog(this, "Nombre de usuario:");
            if (usuario != null && !usuario.trim().isEmpty()) {
                cargarAuditoriaPorUsuario(usuario);
            }
        });
        
        verTodosBtn.addActionListener(e -> cargarAuditoria());
        
        cerrarBtn.addActionListener(e -> dispose());
    }
    
    private void cargarAuditoria() {
        listaModel.clear();
        List<EventoAuditoria> eventos = SistemaRBAC.getInstancia().getAuditoriaService().listarTodos();
        for (EventoAuditoria evento : eventos) {
            listaModel.addElement(evento.toString());
        }
    }
    
    private void cargarAuditoriaPorUsuario(String usuario) {
        listaModel.clear();
        List<EventoAuditoria> eventos = SistemaRBAC.getInstancia().getAuditoriaService().buscarPorUsuario(usuario);
        for (EventoAuditoria evento : eventos) {
            listaModel.addElement(evento.toString());
        }
    }
}
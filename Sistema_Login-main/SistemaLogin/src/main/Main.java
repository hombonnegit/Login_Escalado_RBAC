package main;

import vista.LoginFrame;
import modelo.*;
import sistema.SistemaRBAC;
import factory.RolFactory;

public class Main {
    public static void main(String[] args) {
        SistemaRBAC sistema = SistemaRBAC.getInstancia();
        
        // Crear usuarios de prueba solo si no existen
        if (sistema.buscarUsuario("juan") == null) {
            Usuario juan = new Usuario("juan", "1234", RolFactory.crearPersonal());
            sistema.registrarUsuario(juan);
        }
        
        if (sistema.buscarUsuario("ana") == null) {
            Usuario ana = new Usuario("ana", "admin", RolFactory.crearAdministrador());
            sistema.registrarUsuario(ana);
        }

        // Iniciar interfaz
        new LoginFrame().setVisible(true);
    }
}
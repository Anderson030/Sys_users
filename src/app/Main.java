package app;

import app.Model.Administrador;
import app.Model.Cliente;
import app.Model.Usuario;
import app.service.UsuarioService;

import javax.swing.*;
import java.util.List;

public class Main {

    private static final UsuarioService service = new UsuarioService();

    public static void main(String[] args) {
        UIManager.put("OptionPane.okButtonText", "OK");
        UIManager.put("OptionPane.cancelButtonText", "Cancelar");

        while (true) {
            String[] opciones = {
                    "1) Registrar ADMIN",
                    "2) Registrar CLIENTE",
                    "3) Login",
                    "4) Listado de CLIENTES",
                    "5) Salir"
            };
            String op = (String) JOptionPane.showInputDialog(
                    null,
                    "¿Qué deseas hacer?",
                    "MENÚ PRINCIPAL",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (op == null || op.startsWith("5")) break;

            try {
                switch (op.charAt(0)) {
                    case '1' -> registrarAdmin();
                    case '2' -> registrarCliente();
                    case '3' -> doLogin();
                    case '4' -> listarClientesPublico();
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Validación", JOptionPane.WARNING_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    private static void registrarAdmin() {
        String nombre = input("Nombre:");
        String email = input("Email:");
        String pass  = input("Password (>=6):");
        service.registrarAdmin(nombre, email, pass);
        msg("Administrador creado :)");
    }

    private static void registrarCliente() {
        String nombre = input("Nombre:");
        String email = input("Email:");
        String pass  = input("Password (>=6):");
        String tel   = input("Teléfono:");
        String dir   = input("Dirección:");
        service.registrarCliente(nombre, email, pass, tel, dir);
        msg("Cliente creado :)");
    }

    private static void doLogin() {
        String email = input("Email:");
        String pass  = input("Password:");
        Usuario u = service.login(email, pass);

        if (u == null) {
            msg("Credenciales inválidas o usuario bloqueado ");
            return;
        }


        msg("Bienvenido, " + u.getNombre() + "\nRol: " + u.getClass().getSimpleName() +
                "\n" + u.rolDescripcion());

        if (u instanceof Administrador) {
            menuAdmin((Administrador) u);
        } else if (u instanceof Cliente) {
            menuCliente((Cliente) u);
        }
    }

    private static void listarClientesPublico() {
        List<app.Model.Usuario> clientes = service.listarSoloClientes();
        if (clientes.isEmpty()) { msg("No hay clientes"); return; }
        StringBuilder sb = new StringBuilder("== LISTA DE CLIENTES ==\n");
        for (Usuario c : clientes) sb.append(c.resumenFila()).append("\n");
        area(sb.toString());
    }


    private static void menuAdmin(Administrador admin) {
        while (true) {
            String[] ops = {
                    "1) Ver listado de TODOS los usuarios",
                    "2) Bloquear usuario por email",
                    "3) Desbloquear usuario por email",
                    "4) Mostrar MI perfil",
                    "5) Cerrar sesión"
            };
            String op = (String) JOptionPane.showInputDialog(null, "Acciones de ADMIN", "ADMIN",
                    JOptionPane.QUESTION_MESSAGE, null, ops, ops[0]);
            if (op == null || op.startsWith("5")) break;
            switch (op.charAt(0)) {
                case '1' -> verListadoTodos();
                case '2' -> bloquear();
                case '3' -> desbloquear();
                case '4' -> area(admin.mostrarPerfil());
            }
        }
    }

    private static void verListadoTodos() {
        List<Usuario> lista = service.listarUsuarios();
        if (lista.isEmpty()) { msg("No hay usuarios registrados"); return; }
        StringBuilder sb = new StringBuilder(".-.-.-.-. LISTA DE USUARIOS .-.-.-.-.\n");
        for (Usuario u : lista) sb.append(u.resumenFila()).append("\n");
        area(sb.toString());
    }

    private static void bloquear() {
        String email = input("Email a BLOQUEAR:");
        boolean ok = service.bloquearUsuarioPorEmail(email);
        msg(ok ? "Usuario bloqueado :v" : "No se pudo bloquear (no existe o ya está bloqueado)");
    }

    private static void desbloquear() {
        String email = input("Email a DESBLOQUEAR:");
        boolean ok = service.desbloquearUsuarioPorEmail(email);
        msg(ok ? "Usuario desbloqueado :)" : "No se pudo desbloquear (no existe o ya está activo)");
    }


    private static void menuCliente(Cliente cliente) {
        while (true) {
            String[] ops = {
                    "1) Mostrar mi perfil",
                    "2) Actualizar teléfono",
                    "3) Actualizar dirección",
                    "4) Cerrar sesión"
            };
            String op = (String) JOptionPane.showInputDialog(null, "Acciones de CLIENTE", "CLIENTE",
                    JOptionPane.QUESTION_MESSAGE, null, ops, ops[0]);
            if (op == null || op.startsWith("4")) break;

            try {
                switch (op.charAt(0)) {
                    case '1' -> area(cliente.mostrarPerfil());
                    case '2' -> {
                        String tel = input("Nuevo teléfono:");
                        cliente.setTelefono(tel);
                        msg("Teléfono actualizado -_-");
                    }
                    case '3' -> {
                        String dir = input("Nueva dirección:");
                        cliente.setDireccion(dir);
                        msg("Dirección actualizada :3");
                    }
                }
            } catch (IllegalArgumentException e) {
                msg("Validación: " + e.getMessage());
            }
        }
    }

    // --- Helpers UI ---
    private static String input(String label) {
        String v = JOptionPane.showInputDialog(null, label);
        if (v == null) throw new RuntimeException("Operación cancelada");
        return v.trim();
    }

    private static void msg(String m) {
        JOptionPane.showMessageDialog(null, m);
    }

    private static void area(String texto) {
        JTextArea ta = new JTextArea(texto, 15, 50);
        ta.setEditable(false);
        JScrollPane sp = new JScrollPane(ta);
        JOptionPane.showMessageDialog(null, sp, "Salida", JOptionPane.INFORMATION_MESSAGE);
    }
}

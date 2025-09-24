package app.service;

import app.Model.Administrador;
import app.Model.Cliente;
import app.Model.Usuario;
import app.security.Autenticable;

import java.util.ArrayList;
import java.util.List;

public class UsuarioService implements UsuarioInterface, Autenticable {
    private final List<Usuario> usuarios = new ArrayList<>();
    private int secuenciaId = 1;

    public UsuarioService() {

        registrarAdmin("Anderson", "admin@memo.com", "admin12");
    }

    @Override
    public Usuario registrarAdmin(String nombre, String email, String password) {
        Usuario u = new Administrador(secuenciaId++, nombre, email, password);
        usuarios.add(u);
        return u;
    }

    @Override
    public Usuario registrarCliente(String nombre, String email, String password,
                                    String telefono, String direccion) {
        Usuario u = new Cliente(secuenciaId++, nombre, email, password, telefono, direccion);
        usuarios.add(u);
        return u;
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios);
    }

    @Override
    public List<Usuario> listarSoloClientes() {
        List<Usuario> out = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u instanceof Cliente) out.add(u);
        }
        return out;
    }

    @Override
    public boolean bloquearUsuarioPorEmail(String email) {
        Usuario u = buscarPorEmail(email);
        if (u != null && u.isActivo()) {
            u.setActivo(false);
            return true;
        }
        return false;
    }

    @Override
    public boolean desbloquearUsuarioPorEmail(String email) {
        Usuario u = buscarPorEmail(email);
        if (u != null && !u.isActivo()) {
            u.setActivo(true);
            return true;
        }
        return false;
    }

    @Override
    public Usuario buscarPorEmail(String email) {
        if (email == null) return null;
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email.trim())) return u;
        }
        return null;
    }


    @Override
    public Usuario login(String email, String password) {
        Usuario u = buscarPorEmail(email);
        if (u != null && u.checkPassword(password) && u.isActivo()) {
            return u;
        }
        return null;
    }
}

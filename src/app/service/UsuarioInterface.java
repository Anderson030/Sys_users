package app.service;

import app.Model.Usuario;
import java.util.List;

public interface UsuarioInterface {
    Usuario registrarAdmin(String nombre, String email, String password);
    Usuario registrarCliente(String nombre, String email, String password, String telefono, String direccion);

    List<Usuario> listarUsuarios();
    List<Usuario> listarSoloClientes();

    boolean bloquearUsuarioPorEmail(String email);
    boolean desbloquearUsuarioPorEmail(String email);

    Usuario buscarPorEmail(String email);
}

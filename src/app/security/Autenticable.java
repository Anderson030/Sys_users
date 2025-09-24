package app.security;

import app.Model.Usuario;

public interface Autenticable {
    Usuario login(String email, String password);
}

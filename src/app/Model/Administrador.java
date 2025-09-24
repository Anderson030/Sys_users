package app.Model;

public class Administrador extends Usuario {
    public Administrador(int id, String nombre, String email, String password) {
        super(id, nombre, email, password);
    }

    @Override
    public String mostrarPerfil() {
        return "== PERFIL ADMINISTRADOR ==\n" +
                "Nombre: " + getNombre() + "\n" +
                "Email : " + getEmail() + "\n" +
                "Estado: " + (isActivo() ? "ACTIVO" : "BLOQUEADO");
    }

    @Override
    public String rolDescripcion() {
        return "Admin: gestiona usuarios (bloquear/desbloquear, ver listados).";
    }
}

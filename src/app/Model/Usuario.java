package app.Model;

public abstract class Usuario {
    private int id;
    private String nombre;
    private String email;
    private String password;
    private boolean activo = true; // true=activo, false=bloqueado


    public Usuario(int id, String nombre, String email, String password) {
        setId(id);
        setNombre(nombre);
        setEmail(email);
        setPassword(password);
    }


    public int getId() { return id; }
    private void setId(int id) {
        if (id < 0) throw new IllegalArgumentException("Id inválido");
        this.id = id;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        this.nombre = nombre.trim();
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || !email.contains("@") || !email.contains("."))
            throw new IllegalArgumentException("Email inválido (debe contener @ y dominio)");
        this.email = email.trim().toLowerCase();
    }


    public void setPassword(String password) {
        if (password == null || password.length() < 6)
            throw new IllegalArgumentException("La contraseña debe tener mínimo 6 caracteres");
        this.password = password;
    }
    public boolean checkPassword(String raw) {
        return this.password.equals(raw);
    }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }


    public abstract String mostrarPerfil();
    public abstract String rolDescripcion();

    public String resumenFila() {
        return String.format("#%d | %-12s | %-25s | %-10s | %s",
                id, getClass().getSimpleName(), email, (activo ? "ACTIVO" : "BLOQUEADO"), nombre);
    }
}

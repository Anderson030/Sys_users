package app.Model;

public class Cliente extends Usuario {
    private String telefono;
    private String direccion;

    public Cliente(int id, String nombre, String email, String password,
                   String telefono, String direccion) {
        super(id, nombre, email, password);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty())
            throw new IllegalArgumentException("El teléfono no puede estar vacío");
        this.telefono = telefono.trim();
    }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) {
        if (direccion == null || direccion.trim().isEmpty())
            throw new IllegalArgumentException("La dirección no puede estar vacía");
        this.direccion = direccion.trim();
    }

    @Override
    public String mostrarPerfil() {
        return "== PERFIL CLIENTE ==\n" +
                "Nombre   : " + getNombre() + "\n" +
                "Email    : " + getEmail() + "\n" +
                "Teléfono : " + telefono + "\n" +
                "Dirección: " + direccion + "\n" +
                "Estado   : " + (isActivo() ? "ACTIVO" : "BLOQUEADO");
    }

    @Override
    public String rolDescripcion() {
        return "Cliente: puede actualizar su teléfono y dirección.";
    }
}
package udla.jcomina.model;

public class Cliente extends Persona{
    private String email;
    private String direccion;
    private Zona sectordondevive;





    public Cliente(String nombre, String telefono, int cedula, String email, String direccion, Zona sectordondevive) {
        super(nombre, telefono, cedula);
        this.email = email;
        this.direccion = direccion;
        this.sectordondevive = sectordondevive;
    }

    public Cliente(int idPerosona, String nombre, String telefono, int cedula, String email, String direccion, Zona sectordondevive) {
        super(idPerosona, nombre, telefono, cedula);
        this.email = email;
        this.direccion = direccion;
        this.sectordondevive = sectordondevive;
    }

    public Cliente(int idPersona) {
        super(null, null, 0);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Zona getSectordondevive() {
        return sectordondevive;
    }

    public void setSectordondevive(Zona sectordondevive) {
        this.sectordondevive = sectordondevive;
    }




    public String toString() {
        return super.toString() +
                " Email: " + email +
                " Dirección: " + direccion +
                " Zona: " + sectordondevive;
    }



}

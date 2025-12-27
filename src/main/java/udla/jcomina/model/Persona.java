package udla.jcomina.model;

abstract public class Persona {
    protected int idPerosona;
    protected String nombre;
    protected String telefono;
    protected int cedula;

    public Persona() {
    }

    public Persona(String nombre, String telefono, int cedula) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.cedula = cedula;
    }

    public Persona(int idPerosona, String nombre, String telefono, int cedula) {
        this.idPerosona = idPerosona;
        this.nombre = nombre;
        this.telefono = telefono;
        this.cedula = cedula;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public int getIdPerosona() {
        return idPerosona;
    }

    public void setIdPerosona(int idPerosona) {
        this.idPerosona = idPerosona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String toString(){
        return " Id: " + idPerosona +
                "Nombre: " + nombre +
                "Telefono: " + telefono +
                "Cedula: " + cedula;
    }




}

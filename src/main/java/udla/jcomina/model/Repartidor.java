package udla.jcomina.model;

public class Repartidor extends Persona{
    private Zona lugar;
    private TipoVehiculo vehiculo;
    private estadoRepartidor estado;

    public Repartidor(String nombre, String telefono, int cedula, Zona lugar, TipoVehiculo vehiculo, estadoRepartidor estado) {
        super(nombre, telefono, cedula);
        this.lugar = lugar;
        this.vehiculo = vehiculo;
        this.estado = estado;
    }

    public Repartidor(int idPerosona, String nombre, String telefono, int cedula, Zona lugar, TipoVehiculo vehiculo, estadoRepartidor estado) {
        super(idPerosona, nombre, telefono, cedula);
        this.lugar = lugar;
        this.vehiculo = vehiculo;
        this.estado = estado;
    }

    public Repartidor(int idPersona, String nombre) {
        super(nombre, null, 0);
    }

    public Repartidor(int idPersona) {
        super(null, null, 0);
    }


    public Zona getLugar() {
        return lugar;
    }

    public void setLugar(Zona lugar) {
        this.lugar = lugar;
    }

    public TipoVehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(TipoVehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public estadoRepartidor getEstado() {
        return estado;
    }

    public void setEstado(estadoRepartidor estado) {
        this.estado = estado;
    }

    public String toString(){
        return super.toString() +
                "Lugar: " + lugar +
                " Vehiculo: " + vehiculo +
                " Estado: " + estado;
    }
}

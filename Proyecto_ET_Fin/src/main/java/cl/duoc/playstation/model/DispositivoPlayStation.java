package cl.duoc.playstation.model;

public abstract class DispositivoPlayStation {

    public static final int ANIO_MINIMO = 2013;
    public static final int ANIO_MAXIMO = 2026;

    private int id;
    private String nombreModelo;
    private String cliente;
    private int anioFabricacion;

    public DispositivoPlayStation(String nombreModelo, String cliente, int anioFabricacion) {
        setNombreModelo(nombreModelo);
        setCliente(cliente);
        setAnioFabricacion(anioFabricacion);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0 ){
            throw new IllegalArgumentException("El id debe ser mayor a 0 ");
        }
        this.id = id;
    }

    public String getNombreModelo() {
        return nombreModelo;
    }

    public void setNombreModelo(String nombreModelo) {
        if (nombreModelo == null || nombreModelo.isBlank()) {
            throw new IllegalArgumentException("El modelo del dispositivo no puede estar vacío.");
        }
        this.nombreModelo = nombreModelo.trim();
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        if (cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("El cliente no puede estar vacío.");
        }
        this.cliente = cliente.trim();
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        if (anioFabricacion < ANIO_MINIMO || anioFabricacion > ANIO_MAXIMO) {
            throw new IllegalArgumentException("El año de fabricación debe estar entre 2013 y 2026.");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public abstract String getTipo(); //devuelve si es consola o mando
    public abstract double calcularCostoMantencion(); //devuelve costo mantencion si esque
}

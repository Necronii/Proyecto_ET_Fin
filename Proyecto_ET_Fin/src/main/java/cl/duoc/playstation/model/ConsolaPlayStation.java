package cl.duoc.playstation.model;

public class ConsolaPlayStation extends DispositivoPlayStation implements GarantiaExtendida {

    public static final String TIPO = "Consola PlayStation";
    private static final double COSTO_BASE = 35000;
    private static final double COSTO_POR_TB = 10000;
    private static final double RECARGO_LECTOR = 0.20;

    private String edicion;
    private int capacidadTb;
    private boolean lectorDisco;
    private boolean garantiaActiva;

    public ConsolaPlayStation(String nombreModelo, String cliente, int anioFabricacion, String edicion,
                              int capacidadTb, boolean lectorDisco, boolean garantiaActiva) {
        super(nombreModelo, cliente, anioFabricacion);
        setEdicion(edicion);
        setCapacidadTb(capacidadTb);
        this.lectorDisco = lectorDisco;
        this.garantiaActiva = garantiaActiva;
    }

    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String edicion) {
        if (edicion == null || edicion.isBlank()) {
            throw new IllegalArgumentException("La edición de la consola no puede estar vacía.");
        }
        this.edicion = edicion.trim();
    }

    public int getCapacidadTb() {
        return capacidadTb;
    }

    public void setCapacidadTb(int capacidadTb) {
        if (capacidadTb < 1 || capacidadTb > 4) {
            throw new IllegalArgumentException("La capacidad de almacenamiento debe estar entre 1 y 4 TB.");
        }
        this.capacidadTb = capacidadTb;
    }
    public boolean isLectorDisco() {
        return lectorDisco;
    }

    public void setLectorDisco(boolean lectorDisco) {
        this.lectorDisco = lectorDisco;
    }

    @Override
    public boolean isGarantiaActiva() {
        return garantiaActiva;
    }

    @Override
    public void setGarantiaActiva(boolean garantiaActiva) {
        this.garantiaActiva = garantiaActiva;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularCostoMantenimiento() {
        double costo = COSTO_BASE + (capacidadTb * COSTO_POR_TB);
        if (lectorDisco) {
            costo += costo * RECARGO_LECTOR;
        }
        return costo;
    }
}

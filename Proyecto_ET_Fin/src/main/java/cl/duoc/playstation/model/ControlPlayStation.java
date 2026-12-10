package cl.duoc.playstation.model;

public class ControlPlayStation extends DispositivoPlayStation {

    public static final String TIPO = "Control PlayStation";
    private static final double COSTO_BASE = 18000;
    private static final double COSTO_POR_ANTIGUEDAD = 2000;
    private static final double RECARGO_EDICION_PRO = 0.35;

    private String tipoConexion;
    private boolean edicionPro;

    public ControlPlayStation(String nombreModelo, String cliente, int anioFabricacion,
                              String tipoConexion, boolean edicionPro) {
        super(nombreModelo, cliente, anioFabricacion);
        setTipoConexion(tipoConexion);
        this.edicionPro = edicionPro;
    }

    public String getTipoConexion() {
        return tipoConexion;
    }

    public void setTipoConexion(String tipoConexion) {
        if (tipoConexion == null || tipoConexion.isBlank()) {
            throw new IllegalArgumentException("El tipo de conexión del control no puede estar vacío.");
        }
        this.tipoConexion = tipoConexion.trim();
    }

    public boolean isEdicionPro() {
        return edicionPro;
    }

    public void setEdicionPro(boolean edicionPro) {
        this.edicionPro = edicionPro;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularCostoMantenimiento() {
        int antiguedad = ANIO_MAXIMO - getAnioFabricacion();
        double costo = COSTO_BASE + (antiguedad * COSTO_POR_ANTIGUEDAD);
        if (edicionPro) {
            costo += costo * RECARGO_EDICION_PRO;
        }
        return costo;
    }
}
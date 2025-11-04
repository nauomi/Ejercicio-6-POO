public class DronRiego extends Dispositivo implements Medible, Accionable, Registrable {
    private double capacidadTanque;
    private String tipoCamara;

    public DronRiego(int id, String nombre, String fabricante, double consumo,
                     double capacidadTanque, String tipoCamara) {
        super(id, nombre, fabricante, consumo);
        this.capacidadTanque = capacidadTanque;
        this.tipoCamara = tipoCamara;
    }

    @Override
    public void medir() {
        // Simula mediciones (sin impresión)
    }

    @Override
    public void ejecutarAccion() {
        // Simula acción (regar, tomar fotos, etc.)
    }

    @Override
    public void registrar() {
        // Simula registro de datos o imágenes
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tipo: Dron Riego | Tanque: %.1f L | Cámara: %s",
                capacidadTanque, tipoCamara);
    }
}

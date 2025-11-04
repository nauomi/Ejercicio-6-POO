public class EstacionClimatica extends Dispositivo implements Medible, Registrable {
    private double temperatura;
    private double presion;

    public EstacionClimatica(int id, String nombre, String fabricante, double consumo,
                             double temperatura, double presion) {
        super(id, nombre, fabricante, consumo);
        this.temperatura = temperatura;
        this.presion = presion;
    }

    @Override
    public void medir() {
        this.temperatura = 15 + Math.random() * 10;
        this.presion = 1000 + Math.random() * 50;
    }

    @Override
    public void registrar() {
        // Simula guardar datos
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tipo: Estación Climática | Temp: %.1f°C | Presión: %.1f hPa",
                temperatura, presion);
    }
}

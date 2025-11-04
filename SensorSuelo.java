public class SensorSuelo extends Dispositivo implements Medible, Registrable {
    private double humedad;
    private double ph;

    public SensorSuelo(int id, String nombre, String fabricante, double consumo,
                       double humedad, double ph) {
        super(id, nombre, fabricante, consumo);
        this.humedad = humedad;
        this.ph = ph;
    }

    @Override
    public void medir() {
        // Simula mediciones internas
        this.humedad = Math.random() * 100;
        this.ph = 4 + Math.random() * 4;
    }

    @Override
    public void registrar() {
        // Simula registro de datos
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tipo: Sensor de Suelo | Humedad: %.1f%% | pH: %.1f",
                humedad, ph);
    }
}

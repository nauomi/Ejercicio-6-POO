public abstract class Dispositivo implements Comparable<Dispositivo> {
    private int id;
    private String nombre;
    private String fabricante;
    private double consumo; // en watts

    public Dispositivo(int id, String nombre, String fabricante, double consumo) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumo = consumo;
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFabricante() { return fabricante; }
    public double getConsumo() { return consumo; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }
    public void setConsumo(double consumo) { this.consumo = consumo; }

    @Override
    public String toString() {
        return String.format("ID: %d | Nombre: %s | Fabricante: %s | Consumo: %.2f W",
                id, nombre, fabricante, consumo);
    }

    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.consumo, otro.consumo);
    }
}

import java.util.*;

public class ControladorDispositivos {
    private List<Dispositivo> catalogo = new ArrayList<>();

    public void initCatalogo() {
        catalogo.add(new SensorSuelo(1, "SoilSense", "AgroTech", 5.5, 45.0, 6.5));
        catalogo.add(new EstacionClimatica(2, "ClimaPro", "MeteoCorp", 12.0, 22.0, 1012));
        catalogo.add(new DronRiego(3, "SkyDrop", "AeroFarm", 35.0, 10.0, "HD"));
        catalogo.add(new SensorSuelo(4, "TerraScan", "BioSystems", 4.8, 50, 7.0));
        catalogo.add(new EstacionClimatica(5, "WeatherEye", "SkyLabs", 15.0, 18, 1005));
        catalogo.add(new DronRiego(6, "HydroBee", "DroneX", 40.0, 8.5, "IR"));
        catalogo.add(new SensorSuelo(7, "EcoRoot", "EcoTech", 6.0, 55, 6.8));
        catalogo.add(new EstacionClimatica(8, "StormTrack", "Climatech", 11.0, 20, 1008));
        catalogo.add(new DronRiego(9, "AgriFly", "CropDrone", 45.0, 12.0, "4K"));
        catalogo.add(new SensorSuelo(10, "SoilCheck", "GreenFarm", 5.2, 47, 6.4));
    }

    public List<Dispositivo> getCatalogo() {
        return catalogo;
    }

    public Dispositivo buscar(int id) {
        for (Dispositivo d : catalogo)
            if (d.getId() == id)
                return d;
        return null;
    }

    public Dispositivo buscar(String nombre) {
        for (Dispositivo d : catalogo)
            if (d.getNombre().equalsIgnoreCase(nombre))
                return d;
        return null;
    }

    public void ordenarPorConsumo() {
        Collections.sort(catalogo);
    }
}

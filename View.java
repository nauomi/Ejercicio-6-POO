import java.util.List;
import java.util.Scanner;

public class View {
    private Scanner sc = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Listar dispositivos");
        System.out.println("2. Buscar por ID");
        System.out.println("3. Buscar por nombre");
        System.out.println("4. Ordenar por consumo");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
        return Integer.parseInt(sc.nextLine());
    }

    public void mostrarLista(List<Dispositivo> dispositivos) {
        for (Dispositivo d : dispositivos)
            System.out.println(d);
    }

    public void mostrarDetalle(Dispositivo d) {
        if (d != null)
            System.out.println("\n" + d);
        else
            System.out.println("No se encontró el dispositivo.");
    }

    public String pedirTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    public int pedirEntero(String mensaje) {
        System.out.print(mensaje);
        return Integer.parseInt(sc.nextLine());
    }
}

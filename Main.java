public class Main {
    public static void main(String[] args) {
        ControladorDispositivos controlador = new ControladorDispositivos();
        controlador.initCatalogo();

        View vista = new View();
        int opcion;

        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {
                case 1:
                    vista.mostrarLista(controlador.getCatalogo());
                    break;

                case 2:
                    int id = vista.pedirEntero("Ingrese el ID: ");
                    vista.mostrarDetalle(controlador.buscar(id));
                    break;

                case 3:
                    String nombre = vista.pedirTexto("Ingrese el nombre: ");
                    vista.mostrarDetalle(controlador.buscar(nombre));
                    break;

                case 4:
                    controlador.ordenarPorConsumo();
                    System.out.println("Dispositivos ordenados por consumo:");
                    vista.mostrarLista(controlador.getCatalogo());
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }
}

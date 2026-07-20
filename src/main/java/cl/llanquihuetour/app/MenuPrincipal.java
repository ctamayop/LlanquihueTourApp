package cl.llanquihuetour.app;

import cl.llanquihuetour.model.Producto;
import cl.llanquihuetour.service.AgenciaService;

import java.util.Scanner;

/**
 * Administra el menú principal mostrado en consola
 * Permite consultar personas, clientes, productos y órdenes,
 * además de buscar productos por nombre
 */
public class MenuPrincipal {

    private AgenciaService agenciaService;
    private Scanner scanner;

    /**
     * Crea el menú utilizando el servicio principal de la agencia
     *
     * @param agenciaService servicio que ejecuta las operaciones del sistema
     */
    public MenuPrincipal(AgenciaService agenciaService) {
        this.agenciaService = agenciaService;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Mantiene el menú activo hasta que el usuario seleccione salir
     */
    public void iniciar() {

        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion();
            ejecutarOpcion(opcion);

        } while (opcion != 0);
    }

    /**
     * Muestra las opciones disponibles en la consola
     */
    private void mostrarMenu() {
        System.out.println("\n===== LLANQUIHUE TOUR =====");
        System.out.println("1. Mostrar personas registradas");
        System.out.println("2. Mostrar clientes");
        System.out.println("3. Mostrar productos");
        System.out.println("4. Buscar producto por nombre");
        System.out.println("5. Mostrar órdenes de compra");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    /**
     * Lee la opción ingresada y controla que sea un número entero
     *
     * @return opción seleccionada o -1 si el dato no es válido
     */
    private int leerOpcion() {

        try {
            return Integer.parseInt(scanner.nextLine());

        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Ejecuta la acción correspondiente a la opción seleccionada
     *
     * @param opcion número ingresado por el usuario
     */
    private void ejecutarOpcion(int opcion) {

        switch (opcion) {

            case 1:
                System.out.println("\n=== PERSONAS REGISTRADAS ===");
                agenciaService.mostrarPersonas();
                break;

            case 2:
                System.out.println("\n=== CLIENTES REGISTRADOS ===");
                agenciaService.mostrarClientes();
                break;

            case 3:
                System.out.println("\n=== PRODUCTOS DISPONIBLES ===");
                agenciaService.mostrarProductos();
                break;

            case 4:
                buscarProducto();
                break;

            case 5:
                System.out.println("\n=== ÓRDENES DE COMPRA ===");
                agenciaService.mostrarOrdenes();
                break;

            case 0:
                System.out.println("Programa finalizado.");
                break;

            default:
                System.out.println(
                        "Opción no válida. Intente nuevamente."
                );
        }
    }

    /**
     * Solicita el nombre de un producto y muestra
     * el resultado de la búsqueda
     */
    private void buscarProducto() {

        System.out.print("Ingrese el nombre del producto: ");
        String nombre = scanner.nextLine();

        Producto producto =
                agenciaService.buscarProductoPorNombre(nombre);

        if (producto != null) {
            System.out.println("\n=== PRODUCTO ENCONTRADO ===");
            System.out.println(producto);

        } else {
            System.out.println(
                    "No se encontró un producto con ese nombre."
            );
        }
    }
}
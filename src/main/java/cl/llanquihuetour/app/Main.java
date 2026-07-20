package cl.llanquihuetour.app;

import cl.llanquihuetour.model.Cliente;
import cl.llanquihuetour.model.Direccion;
import cl.llanquihuetour.model.Empleado;
import cl.llanquihuetour.model.OrdenDeCompra;
import cl.llanquihuetour.model.Producto;
import cl.llanquihuetour.model.Proveedor;
import cl.llanquihuetour.model.Rut;
import cl.llanquihuetour.model.Tarjeta;
import cl.llanquihuetour.service.AgenciaService;
import cl.llanquihuetour.utils.RutInvalidoException;

/**
 * Clase principal que inicia la aplicación
 * Carga los productos desde el archivo de texto,
 * crea los datos de prueba y abre el menú del sistema
 */
public class Main {

    /**
     * Punto de entrada de la aplicación
     *
     * @param args argumentos recibidos al ejecutar el programa
     */
    public static void main(String[] args) {

        AgenciaService agenciaService = new AgenciaService();

        // Carga los productos turísticos almacenados en el archivo externo.
        agenciaService.cargarProductosDesdeArchivo(
                "src/main/resources/productos.txt"
        );

        /*
         * Controla los posibles errores producidos
         * durante la creación de objetos Rut.
         */
        try {

            Direccion direccionCliente = new Direccion(
                    "Avenida Los Volcanes",
                    125,
                    "Llanquihue",
                    "Los Lagos"
            );

            Tarjeta tarjeta = new Tarjeta(
                    "1111222233334444",
                    "Crédito",
                    "12/2028"
            );

            Cliente cliente = new Cliente(
                    new Rut("12.345.678-5"),
                    "Camila González",
                    "912345678",
                    "camila@email.cl",
                    direccionCliente,
                    tarjeta
            );

            Direccion direccionEmpleado = new Direccion(
                    "Calle Los Alerces",
                    450,
                    "Puerto Montt",
                    "Los Lagos"
            );

            Empleado empleado = new Empleado(
                    new Rut("18.765.432-1"),
                    "Diego Martínez",
                    "923456789",
                    "diego@llanquihuetour.cl",
                    direccionEmpleado,
                    "Guía turístico",
                    850000
            );

            Direccion direccionProveedor = new Direccion(
                    "Ruta 5 Sur",
                    250,
                    "Puerto Varas",
                    "Los Lagos"
            );

            Proveedor proveedor = new Proveedor(
                    new Rut("16.543.210-K"),
                    "María Soto",
                    "934567890",
                    "contacto@transportesdelsur.cl",
                    direccionProveedor,
                    "Transportes del Sur",
                    "Transporte turístico"
            );

            // Registra distintos tipos de personas en la lista polimórfica.
            agenciaService.registrarPersona(cliente);
            agenciaService.registrarPersona(empleado);
            agenciaService.registrarPersona(proveedor);

            // Busca los productos cargados previamente desde el archivo.
            Producto paseoLacustre =
                    agenciaService.buscarProductoPorNombre(
                            "Paseo lacustre"
                    );

            Producto tourGastronomico =
                    agenciaService.buscarProductoPorNombre(
                            "Tour gastronómico"
                    );

            OrdenDeCompra orden = new OrdenDeCompra(
                    1,
                    cliente
            );

            /*
             * Verifica que los productos existan antes
             * de agregarlos a la orden.
             */
            if (paseoLacustre != null) {
                orden.agregarProducto(paseoLacustre);
            }

            if (tourGastronomico != null) {
                orden.agregarProducto(tourGastronomico);
            }

            agenciaService.registrarOrden(orden);

            // Inicia el menú principal y permite utilizar el sistema.
            MenuPrincipal menu =
                    new MenuPrincipal(agenciaService);

            menu.iniciar();

        } catch (RutInvalidoException e) {

            System.out.println(
                    "Error al registrar el RUT: "
                            + e.getMessage()
            );
        }
    }
}
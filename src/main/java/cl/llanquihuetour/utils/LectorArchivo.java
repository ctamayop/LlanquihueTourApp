package cl.llanquihuetour.utils;

import cl.llanquihuetour.model.Producto;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Clase utilitaria encargada de leer los productos
 * almacenados en un archivo de texto
 */
public class LectorArchivo {

    /**
     * Lee un archivo de productos y convierte cada línea
     * válida en un objeto de tipo Producto
     *
     * El formato esperado por línea es:
     * nombre;descripcion;precio
     *
     * @param ruta ubicación del archivo que será leído
     * @return colección con los productos cargados
     */
    public static ArrayList<Producto> cargarProductos(String ruta) {

        ArrayList<Producto> productos = new ArrayList<>();

        /*
         * El try-with-resources cierra automáticamente
         * el lector cuando termina la lectura.
         */
        try (BufferedReader lector =
                     new BufferedReader(new FileReader(ruta))) {

            String linea;

            // Lee el archivo línea por línea hasta llegar al final.
            while ((linea = lector.readLine()) != null) {

                // Separa los datos utilizando el punto y coma.
                String[] datos = linea.split(";");

                /*
                 * Verifica que la línea contenga nombre,
                 * descripción y precio.
                 */
                if (datos.length != 3) {
                    System.out.println(
                            "Línea omitida por formato incorrecto: " + linea
                    );
                    continue;
                }

                String nombre = datos[0];
                String descripcion = datos[1];
                int precio = Integer.parseInt(datos[2]);

                Producto producto = new Producto(
                        nombre,
                        descripcion,
                        precio
                );

                productos.add(producto);
            }

        } catch (IOException e) {
            System.out.println(
                    "Error al leer el archivo: " + e.getMessage()
            );

        } catch (NumberFormatException e) {
            System.out.println(
                    "El precio de uno de los productos no es válido."
            );
        }

        return productos;
    }
}
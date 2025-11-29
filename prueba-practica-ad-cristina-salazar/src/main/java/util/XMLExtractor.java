package util;

import dao.ProductoDAO;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import model.Listado;
import model.Producto;

import java.io.File;
import java.sql.SQLException;
import java.util.List;

public class XMLExtractor {


    private ProductoDAO productoDAO = new ProductoDAO();

    public void importarProductoXML() {
        try {
            // CORRECCIÓN 1: El contexto debe ser la clase Raíz (Listado), no el producto individual
            JAXBContext context = JAXBContext.newInstance(Listado.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            // CORRECCIÓN 2: El objeto que recuperas es el Listado (la caja grande)
            File archivo = new File("productos.xml");
            Listado listaContenedora = (Listado) unmarshaller.unmarshal(archivo);

            // Verificamos que no sea null para evitar errores
            if (listaContenedora.getListado() != null) {

                // CORRECCIÓN 3: Recorremos la lista. Cada elemento dentro es un 'Producto'
                for (Producto item : listaContenedora.getListado()) {

                    // Insertamos en la BD
                    System.out.println("Insertando: " + item.getNombre());
                    productoDAO.insertarProducto(item);
                }
            }

            System.out.println("Importación finalizada.");

        } catch (JAXBException e) {
            System.out.println("Error leyendo XML: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Error general: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
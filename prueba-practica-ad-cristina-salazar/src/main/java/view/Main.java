package view;

import dao.ProductoDAO;
import model.Listado;
import model.Producto;
import util.DatUtilities;
import util.XMLExtractor;
import util.XMLUtilities;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {


        DatUtilities datUtil = new DatUtilities();

 // --- PROBAR A GENERAR EL DAT ---

//        System.out.println("Generando el .dat...");
//        datUtil.escribirListado("src/main/resources/productos.dat", new Listado().getListado());


// --- PROBAR A LEER EL DAT ---

//        System.out.println("Leyendo el .dat....");
//        datUtil.leerObjetos("src/main/resources/productos.dat");


       List<Producto> productos = new Listado().getListado();

// --- PROBAR A GENERAR XML CON DOM ---

//        System.out.println("Usando DOM para generar archivo XML..");
//       XMLUtilities.lecturaXML(productos);



// ---  PROBAR LA IMPORTACIÓN A LA BASE DE DATOS ---

//        System.out.println("Iniciando importación desde XML a la Base de Datos...");
//        XMLExtractor extractor = new XMLExtractor();
//        extractor.importarProductoXML();
//
//        System.out.println("Fin del programa. Revisa la base de datos.");



// ---  PROBAR ACTUALIZAR PERIFERICOS AUMENTANDO EL PRECIO EN UN 10% ---

        //System.out.println("Actualizando el precio de periféricos con un incremento del 10%...");
        ProductoDAO pDao = new ProductoDAO();
//        pDao.updateOne("Periféricos", 10.0);



 // ---  PROBAR BORRAR UN PRODUCTO ---
        pDao.deleteById(3);
    }


}
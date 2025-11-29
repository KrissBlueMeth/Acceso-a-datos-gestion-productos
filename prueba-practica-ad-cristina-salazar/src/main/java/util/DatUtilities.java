package util;

import model.Producto;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DatUtilities {

    //ESCRIBIR OBJETOS DE UN LISTADO
    public void escribirListado(String path, List<Producto> listado) {

        File file = new File(path);
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {

            fos = new FileOutputStream(file);
            oos = new ObjectOutputStream(fos);
            oos.writeObject(listado);
        } catch (
                FileNotFoundException e) {
            System.out.println("El fichero no existe");
        } catch (
                IOException e) {
            System.out.println("No tienes permisos de escritura");
        } finally {
            try {
                oos.close();
            } catch (IOException e) {
                System.out.println("Error en el cerrado del fichero");
                ;
            }


        }
    }

    //LEER OBJETOS DE UN .DAT

    public void leerObjetos(String path) {
        File file = new File(path);
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        System.out.println("Leyendo archivo: " + path);
        System.out.println("Archivo existe: " + file.exists());
        System.out.println("Tamaño del archivo: " + file.length() + " bytes");

        try {
            fis = new FileInputStream(file);
            ois = new ObjectInputStream(fis);
            List<Producto> listaProductos =(List<Producto>) ois.readObject();



            for (Producto producto : listaProductos) {

                System.out.println(producto.getId());
                System.out.println(producto.getNombre());
                System.out.println(producto.getPrecio());
                System.out.println(producto.getCategoria());

            }
        } catch (FileNotFoundException e) {
            System.out.println("Error, el fichero no se encuentra");
        } catch (IOException e) {
            System.out.println("No tienes permisos de lectura");
        } catch (ClassNotFoundException | ClassCastException e) {
            System.out.println("Error en la clase de lectura: " + e.getMessage());
        } finally {
            try {
                if (ois != null) {
                    ois.close();
                }
            } catch (IOException | NullPointerException e) {
                System.out.println("Error en el cerrado");
            }
        }


    }
}

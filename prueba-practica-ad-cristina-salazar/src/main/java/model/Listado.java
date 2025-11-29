package model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "productos")
@XmlAccessorType(XmlAccessType.FIELD)
@Getter
public class Listado {

    @XmlElement(name = "producto")
    private List<Producto> listado;

    public Listado() {

        this.listado = new ArrayList<>(List.of(
                new Producto(1, "Laptop Gaming MSI", 1000, "Periféricos"),
                new Producto(2, "Silla Ergonómica", 130, "Periféricos"),
                new Producto(3, "Zapatillas Running Nike", 65, "Deportes"),
                new Producto(4, "Cafetera Nespresso", 70, "Hogar"),
                new Producto(5, "Manual de Java Avanzado", 25, "Libros")
        ));
    }
}
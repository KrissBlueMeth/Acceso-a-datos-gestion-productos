package util;

import model.Producto;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.List;

public class XMLUtilities {

    public static void lecturaXML(List<Producto> productos)
    {
        try {

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            Element raiz = doc.createElement("productos");
            doc.appendChild(raiz);

            for (Producto p : productos) {
                Element producto = doc.createElement("producto");
                producto.setAttribute("id", String.valueOf(p.getId()));

                Element nombre = doc.createElement("nombre");
                nombre.setTextContent(p.getNombre());
                producto.appendChild(nombre);

                Element precio = doc.createElement("precio");
                precio.setTextContent(String.valueOf(p.getPrecio()));
                producto.appendChild(precio);

                Element categoria = doc.createElement("categoria");
                categoria.setTextContent(p.getCategoria());
                producto.appendChild(categoria);

                raiz.appendChild(producto);
            }

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("productos.xml"));
            transformer.transform(source, result);

            System.out.println("productos.xml generado correctamente usando DOM.");

        } catch (ParserConfigurationException | TransformerException e) {
            e.printStackTrace();
        }
    }

}

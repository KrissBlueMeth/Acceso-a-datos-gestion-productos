package dao;

import database.DBConnection;
import model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProductoDAO {

    private DBConnection db = new DBConnection();
    Connection connection = db.getConn();

    //•	Inserta los productos desde
    // el XML a la base de datos usando JDBC con PreparedStatement.

    public int insertarProducto(Producto p) {
        int filasAfectadas = 0;

        String sql = "INSERT INTO productos (id, nombre, precio, categoria) VALUES (?,?,?,?)";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, p.getId());
            ps.setString(2, p.getNombre());
            ps.setDouble(3, p.getPrecio());
            ps.setString(4, p.getCategoria());

            filasAfectadas = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al ejecutar la consulta: " + e.getMessage());
        }

        return filasAfectadas;
    }

//  •	Actualiza el precio de todos los productos de categoría
//  «periféricos» incrementándolo un 10 %.

    public int updateOne(String categoria, double porcentaje) {
        int filasAfectadas = 0;

        String sql = "UPDATE productos SET precio = precio * ? WHERE categoria = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            double multiplicador = 1 + porcentaje / 100.0;

            ps.setDouble(1, multiplicador);
            ps.setString(2, categoria);
            // id en el WHERE

            filasAfectadas = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al ejecutar la consulta: " + e.getMessage());
        }

        return filasAfectadas;
    }



//  •	Borra un producto por id dentro de una transacción.
//  Si algo falla, haz rollback.



    public int deleteById(Integer id) {
        int filasAfectadas = 0;
        String sql = "DELETE FROM productos WHERE id = ?";

        try {

            connection.setAutoCommit(false);

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            filasAfectadas = ps.executeUpdate();

            connection.commit();
            System.out.println("Se ha eliminado el producto.");

        } catch (SQLException e) {
            System.out.println("Error al ejecutar la consulta: " + e.getMessage());
            try {
                if (connection != null) {

                    connection.rollback();
                    System.out.println("Se realizó rollback de la operación.");
                }
            } catch (SQLException ex) {
                System.out.println("Error en rollback: " + ex.getMessage());
            }
        } finally {
            try {
                if (connection != null) {

                    connection.setAutoCommit(true);
                }
            } catch (SQLException ex) {
                System.out.println("Error al reactivar autocommit: " + ex.getMessage());
            }
        }

        return filasAfectadas;
    }

}




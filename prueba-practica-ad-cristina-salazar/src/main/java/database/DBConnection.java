package database;

import lombok.Getter;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

@Getter
public class DBConnection {
    private Connection conn;
    private static Properties properties;

    //Esto es para poder usar el archivo properties
    static{
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/dbconfig.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            System.err.println("No se encontro el archivo" + e.getMessage());
        }
    }

    private static final String URL = properties.getProperty("mysql.url");
    private static final String USER = properties.getProperty("mysql.user");
    private static final String PASSWORD = properties.getProperty("mysql.password");


    public DBConnection() {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conectado a la base de datos");
        } catch (Exception e) {
            System.out.println("Error al conectar a la base de datos");
        }
    }




}
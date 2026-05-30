package main;


import java.sql.Connection;
import java.sql.DriverManager;

public class conexion {
    

    Connection conx = null;


    String usuario = "root";
    String password = "123456789";
    String bd = "CRUD_JAAG";
    String local = "localhost";
    String puerto = "3306";


    String url = "jdbc:mysql://" + local + ":" + puerto + "/" + bd;

    public Connection establecerConexion() {


        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conx = DriverManager.getConnection(url, usuario, password);

            System.out.println("Se conectó correctamente");


        } catch (Exception e) {

            System.out.println("Error de conexión: " + e.toString());
        }

        // Devuelve la conexion
        return conx;
    }
}
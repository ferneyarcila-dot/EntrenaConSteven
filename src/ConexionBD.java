import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/entrena_con_steven";
        String usuario = "root";
        String password = "Faagbsag1008@";

        try {

            Connection conexion = DriverManager.getConnection(
                    url,
                    usuario,
                    password
            );

            System.out.println("Conexion exitosa con la base de datos");

            conexion.close();

        } catch (Exception e) {

            System.out.println("Error al conectar");
            System.out.println(e.getMessage());

        }
    }
}
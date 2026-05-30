import java.sql.Connection;
import java.sql.DriverManager;

public class UsuarioDAO {

    public Connection conectar() {

        try {

            String url = "jdbc:mysql://localhost:3306/entrena_con_steven";
            String usuario = "root";
            String password = "Faagbsag1008@";

            Connection conexion =
                    DriverManager.getConnection(
                            url,
                            usuario,
                            password);

            return conexion;

        } catch (Exception e) {

            System.out.println("Error al conectar");
            System.out.println(e.getMessage());

            return null;
        }
    }

public void insertarUsuario() {

    try {

        Connection conexion = conectar();

        String sql =
                "INSERT INTO usuarios(nombre,email,peso,objetivo) " +
                "VALUES('Pedro Lopez','pedro@gmail.com',75.5,'Ganar masa muscular')";

        var sentencia = conexion.createStatement();

        sentencia.executeUpdate(sql);

        System.out.println("Usuario insertado correctamente");

        conexion.close();

    } catch (Exception e) {

        System.out.println("Error al insertar");
        System.out.println(e.getMessage());
    }
}
public void consultarUsuarios() {

    try {

        Connection conexion = conectar();

        String sql = "SELECT * FROM usuarios";

        var sentencia = conexion.createStatement();

        var resultado = sentencia.executeQuery(sql);

        while (resultado.next()) {

            System.out.println(
                resultado.getInt("id") + " - " +
                resultado.getString("nombre") + " - " +
                resultado.getString("email") + " - " +
                resultado.getDouble("peso") + " - " +
                resultado.getString("objetivo")
            );
        }

        conexion.close();

    } catch (Exception e) {

        System.out.println("Error al consultar");
        System.out.println(e.getMessage());
    }
}
public void actualizarUsuario() {

    try {

        Connection conexion = conectar();

        String sql =
            "UPDATE usuarios " +
            "SET objetivo='Perder grasa' " +
            "WHERE nombre='Pedro Lopez'";

        var sentencia = conexion.createStatement();

        sentencia.executeUpdate(sql);

        System.out.println("Usuario actualizado correctamente");

        conexion.close();

    } catch (Exception e) {

        System.out.println("Error al actualizar");
        System.out.println(e.getMessage());
    }
}
public void eliminarUsuario() {

    try {

        Connection conexion = conectar();

        String sql =
            "DELETE FROM usuarios " +
            "WHERE nombre='Pedro Lopez'";

        var sentencia = conexion.createStatement();

        sentencia.executeUpdate(sql);

        System.out.println("Usuario eliminado correctamente");

        conexion.close();

    } catch (Exception e) {

        System.out.println("Error al eliminar");
        System.out.println(e.getMessage());
    }
}
}

public class Main {

    public static void main(String[] args) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        usuarioDAO.insertarUsuario();

        usuarioDAO.consultarUsuarios();

        usuarioDAO.actualizarUsuario();

        usuarioDAO.consultarUsuarios();

        usuarioDAO.eliminarUsuario();

        usuarioDAO.consultarUsuarios();
    }
}

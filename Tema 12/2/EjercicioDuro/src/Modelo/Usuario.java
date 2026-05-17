package Modelo;

public class Usuario {
    private int idUsuario;
    private String Usuario;
    private String Password;

    public Usuario(int idUsuario, String Usuario, String Password) {
        this.idUsuario = idUsuario;
        this.Usuario = Usuario;
        this.Password = Password;

    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public String getUsuario() {
        return Usuario;
    }

    public void setUsuario(String usuario) {
        Usuario = usuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", Usuario=" + Usuario +
                ", Password=" + Password + '}';

    }
}


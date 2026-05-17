package Ejercicio;

public class Poblacion {
    private String nombre;
    private String codigopostal;
    private Integer id;

    public Poblacion(){

    }

    public Poblacion(String nombre, String codigopostal, Integer id) {
        this.nombre = nombre;
        this.codigopostal = codigopostal;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigopostal() {
        return codigopostal;
    }

    public void setCodigopostal(String codigopostal) {
        this.codigopostal = codigopostal;
    }

    @Override
    public String toString() {
        return "{" +
                "nombre='" + nombre + '\'' +
                ", codigopostal='" + codigopostal + '\'' +
                ", id=" + id +
                '}';
    }
}

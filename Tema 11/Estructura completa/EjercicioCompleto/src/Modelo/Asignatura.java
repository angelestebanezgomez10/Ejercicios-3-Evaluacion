package Modelo;

public class Asignatura {
    private int id_Asignatura;
    private String nombre;

    public Asignatura(int idAsignatura, String nombre) {
        this.id_Asignatura = idAsignatura;
        this.nombre = nombre;
    }

    public int getIdAsignatura() {
        return id_Asignatura;
    }

    public void setIdAsignatura(int idAsignatura) {
        this.id_Asignatura = idAsignatura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Asignatura{" +
                "idAsignatura=" + id_Asignatura +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}

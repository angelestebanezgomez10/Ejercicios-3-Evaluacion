package Modelo;

public class Alumno {
    private int id_Alumno;
    private String nombre;
    private int edad;

    public Alumno(int idAlumno, String nombre, int edad) {
        this.id_Alumno = idAlumno;
        this.nombre = nombre;
        this.edad = edad;
    }

    public int getIdAlumno() {
        return id_Alumno;
    }

    public void setIdAlumno(int idAlumno) {
        this.id_Alumno = idAlumno;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "idAlumno=" + id_Alumno +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                '}';
    }
}

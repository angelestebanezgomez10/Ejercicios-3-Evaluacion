package Ejercicio2;

import Ejercicio1.Persona;
import Ejercicio1.PersonaDAO;

public class Main {
    public static void main(String[] args) {
        LibroDAO dao = new LibroDAO();
        dao.crearTabla();
        dao.insertar(new Libro(0,"Pedro y sus aventuras" ,"Juan Pérez", 1975));
        dao.insertar(new Libro(0, "IT","Ana López", 2008));
        System.out.println("Lista de libros:");
        for (Libro l : dao.obtenerTodas()) {
            System.out.println(l.getId_libro() + ": " + l.getTitulo() + " - " + l.getAutor() + " - " + l.getAnio() + " - ");
        }
        dao.actualizar("Joaquín pequeñín", "Juan Pérez Actualizado", 2008);
        dao.eliminar(5);
    }
}

package Ejemplo4;

import java.io.File;

public class Main {
    public static void main(String[] args) {
// Ruta del archivo o directorio a verificar
        String filePath = "c://Descargas//holamundo.txt";
// Crear un objeto File
        File file = new File(filePath);
// Verificar si el archivo o directorio existe
        if (file.exists()) {
            System.out.println("El archivo/directorio existe.");
// Verificar si es un archivo
            if (file.isFile()) {
                System.out.println("Es un archivo.");
                System.out.println("Tamaño: " + file.length() + " bytes");
            }
// Verificar si es un directorio
            if (file.isDirectory()) {
                System.out.println("Es un directorio.");
            }
        } else {
            System.out.println("El archivo/directorio no existe.");
        }
    }
}

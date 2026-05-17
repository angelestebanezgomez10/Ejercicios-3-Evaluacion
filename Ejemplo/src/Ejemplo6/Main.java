package Ejemplo6;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        File objFile1 = new File("C:\\Descargas\\directorio\\otrodirectorio.txt");
        boolean resultado= objFile1.mkdirs();
        System.out.println(resultado);
    }
}

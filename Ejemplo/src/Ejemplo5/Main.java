package Ejemplo5;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
public class Main {
    public static void main(String[] args) {
        try {
            File objFile1 = new File("C:\\Descargas\\directorio");
            objFile1.mkdir();
            File objFile2 = new File("C:\\Descargas\\directorio\\ejemplo1.txt");
            objFile2.createNewFile();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
    }
}
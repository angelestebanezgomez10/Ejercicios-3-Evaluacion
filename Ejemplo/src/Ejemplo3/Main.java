package Ejemplo3;


import java.io.FileOutputStream;
import java.io.IOException;
public class Main {
    public static void main(String[] args) throws IOException {
        try {
            FileOutputStream fos = new FileOutputStream("C:\\Descargas\\nuevo_archivo.bin");
            byte[] datos = { 65, 66, 67 }; // Ejemplo: bytes que representan caracteres ASCII
            fos.write(datos);
            fos.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
    }

}

package Ejemplo3;

import java.io.FileInputStream;
import java.io.IOException;
public class Main2 {
    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("C:\\Descargas\\nuevo_archivo.bin");
            int byteLeido = fis.read();
            while (byteLeido != -1) {
                System.out.print((char) byteLeido);
                byteLeido = fis.read();
            }
            fis.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
    }
}

package Ejemplo2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class Main2 {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("C:\\Descargas\\Ejemplo12.txt");
            BufferedReader br = new BufferedReader(fr);
            String linea = br.readLine();
            while (linea != null) {
                System.out.println(linea);
                linea = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            System.out.print(e.getMessage());
        }
    }
}
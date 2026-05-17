package Ejemplo7;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        File objFile1=new File("C:\\Descargas");
        File[] array=objFile1.listFiles();
        for (File objFile : array) {
            System.out.println(objFile.getName()+ "..........." + objFile.getAbsolutePath());
        }
    }
}

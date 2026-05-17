import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;

public class main {
    public static void main(String[] args) {
        File base = new File("C:\\Descargas");

        for (int i = 1; i <= 5; i++) {
            File carpetaNivel1 = new File(base, "carpeta_" + i);
            carpetaNivel1.mkdir();

            for (int k = 1; k <= 5; k++) {
                File carpetaNivel2 = new File(carpetaNivel1, "subcarpeta_" + k);
                carpetaNivel2.mkdir();


                for (int j = 1; j <= 5; j++) {
                    File csv = new File(carpetaNivel2, "fichero_" + j + "txt");
                    try {
                        csv.createNewFile();
                    } catch (IOException e) {
                        System.out.println(e);
                    }
                }
            }
        }
        System.out.print("\n--- Recoriido del arbol de directorios ---\n");
        recorrerDirectorio(base);
    }
    public static void recorrerDirectorio(File dir){
        File[] Elementos = dir.listFiles();

        for(File f : Elementos){
            System.out.println("Nombre: " + f.getName() + "Tamaño: " + f.length() + "byte");
            System.out.println();

            if(f.isDirectory()){
                recorrerDirectorio(f);
            }
        }
    }
}

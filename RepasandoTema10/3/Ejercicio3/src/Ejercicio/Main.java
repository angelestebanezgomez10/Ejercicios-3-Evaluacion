package Ejercicio;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        String [] arraylinea=new String[3];
        ObjectMapper mapper = new ObjectMapper();
        ArrayList<Poblacion> lista=new ArrayList<Poblacion>();
        try {

            lista.add(new Poblacion("Aranjuez","28300",1));
            String[] nombres = {"Aranjuez", "Valdemoro", "Chinchon", "Villaconejos", "Noblejas"};
            String[] codigos = {"28300", "28480", "28370", "28360", "28450"};

            FileReader fr = new FileReader("C:\\Descargas\\codigos.txt");
            BufferedReader br = new BufferedReader(fr);
            String linea=br.readLine();
            while (linea != null) {
                arraylinea=linea.split("\\|");
                lista.add(new Poblacion(arraylinea[0],arraylinea[1],Integer.parseInt(arraylinea[2])));
                linea=br.readLine();
            }
            br.close();

            System.out.println(lista);

            mapper.writeValue(new File("C:\\Descargas\\codigos.json"), lista);
        }catch(IOException e){
            System.out.println(e.getMessage());

        }
    }
}
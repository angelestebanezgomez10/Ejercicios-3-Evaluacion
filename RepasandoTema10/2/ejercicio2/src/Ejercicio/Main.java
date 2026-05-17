package Ejercicio;

import java.io.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        try{
            String[] nombres = {"Aranjuez", "Valdemoro", "Chinchon", "Villaconejos", "Noblejas"};
            String[] codigos = {"28300", "28480", "28370", "28360", "28450"};

            int contador=0;
            int contador1=0;

            FileWriter fw=new FileWriter("C:\\Descargas\\codigos.txt");
            BufferedWriter bw=new BufferedWriter(fw);

            for(int i=0; i<nombres.length; i++){
                for(int j=0; j<codigos.length; j++){
                    contador++;


                    bw.write(nombres[i]+"|"+codigos[i]+"|"+contador);
                    bw.newLine();
                }
            }
            bw.close();

                FileReader f1 = new FileReader("C:\\Descargas\\codigos.txt");
                BufferedReader b1 = new BufferedReader(f1);

                String linea = b1.readLine();
                String[] arrayCodigopostales = new String[25];
                while (linea != null) {
                   String [] arrayporlinea = linea.split("\\|");
                    linea = b1.readLine();
                    arrayCodigopostales[contador1] = arrayporlinea[1];
                    contador1++;
                    System.out.println(arrayporlinea[1]);
                }
                Integer SumaMedia=0;
                Integer contador2=0;
                for(String resultado:arrayCodigopostales){
                    SumaMedia=SumaMedia+ Integer.parseInt(resultado);
                    contador2++;
                }
                System.out.println("Media de todos los códigos: " + SumaMedia/contador2);


        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}

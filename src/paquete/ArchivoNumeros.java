package paquete;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class ArchivoNumeros {
	public static void generarArchivo(String nombreArchivo, int n) {
        Random random = new Random();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
        	
            writer.write(Integer.toString(n)+"\n");	//define la cantidad numero en el archivo
       
            for (int i = 0; i < n; i++) 
                writer.write(random.nextInt(1_000_000_001)+" ");
            
            writer.newLine();

            System.out.println("Archivo '" + nombreArchivo + "' creado con " + n + " números aleatorios positivos.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	
	public static void generarArchivo(String nombreArchivo, int[] numeros) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
        	
            writer.write(Integer.toString(numeros.length)+"\n");	//define la cantidad numero en el archivo
       
            for (int num:numeros) 
                writer.write(num+" ");
            
            writer.newLine();

            System.out.println("Archivo '" + nombreArchivo + "' creado");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	
	public static int[] leerNumeros(String nombreArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            int n = Integer.parseInt(br.readLine().trim()); // primera línea: cantidad de números
            int[] numeros = new int[n];

            String[] partes = br.readLine().trim().split("\\s+"); // segunda línea: los números
            for (int i = 0; i < n; i++) 
                numeros[i] = Integer.parseInt(partes[i]);
            return numeros;
        } catch (IOException e) {
            e.printStackTrace();
            return new int[0]; // retorna arreglo vacío en caso de error
        }
        
    }

	
}

package paquete;

import java.util.Arrays;

public class AppPruebaOrdenamiento {
	public static void main(String[] args) {
    	int[] numeros = ArchivoNumeros.leerNumeros("1000.in");
    	int[] numeros2 = Arrays.copyOf(numeros, numeros.length);
    	int[] numeros3 = Arrays.copyOf(numeros, numeros.length);
        
        Arrays.sort(numeros);
        RadixSort.radixSort(numeros2);
        RadixSort.radixSort256(numeros3);
        
        if(!Arrays.equals(numeros, numeros2)) {
        	System.out.println("no se ordeno correctamente");
        	return;
        }
        
        if(!Arrays.equals(numeros, numeros3)) {
        	System.out.println("no se ordeno correctamente");
        	return;
        }
        
        System.out.println("ambos ordenamientos fueron ejecutados exitosamente");
        
        ArchivoNumeros.generarArchivo("1000 radixSort.out", numeros2);
        ArchivoNumeros.generarArchivo("1000 radixSort256.out", numeros3);
        
        System.out.println("se imprimeron los numeros ordenados en los archivos .out");
        
	}
}

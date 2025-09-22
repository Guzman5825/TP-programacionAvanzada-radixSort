package paquete;

import java.util.Arrays;

public class AppPruebaVelocidad {
		///aca pruebo el radix sort, y el ordenamiento de coleccion 
	public static void main(String[] args) {
		String[] archivos = { "1000.in", "10000.in", "100000.in", "1000000.in","10000000.in" };

		for (String archivo : archivos) {
			int[] numeros = ArchivoNumeros.leerNumeros(archivo);
			int[] numeros2 = Arrays.copyOf(numeros, numeros.length);
	    	int[] numeros3 = Arrays.copyOf(numeros, numeros.length);
	        
			
			System.out.println("Archivo " + archivo+" , tiempo aproximado:");
			
			long inicio = System.currentTimeMillis();
			RadixSort.radixSort(numeros);
			long fin = System.currentTimeMillis();
			System.out.println("radix sort  10: " + (fin - inicio) + " ms.");
			
			inicio = System.currentTimeMillis();
			Arrays.sort(numeros2); // Ordena ascendente
			fin = System.currentTimeMillis();
			System.out.println("coleccion java: " + (fin - inicio) + " ms.");

			inicio = System.currentTimeMillis();
			RadixSort.radixSort256(numeros3);
			fin = System.currentTimeMillis();
			System.out.println("radix sort 256: " + (fin - inicio) + " ms.");
			
			System.out.println("-----------");
		}
	}

}

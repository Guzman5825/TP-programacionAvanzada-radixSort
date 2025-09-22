package paquete;

import java.util.Arrays;

public class RadixSort {

	// Función de Radix Sort para enteros positivos
	public static void radixSort(int[] arreglo) {
	    int maximo = Arrays.stream(arreglo).max().getAsInt(); // obtener valor máximo

	    for (int exponente = 1; maximo / exponente > 0; exponente *= 10) {
	        ordenarPorDigito(arreglo, exponente);
	    }
	}

	// Counting sort según el dígito actual (ej: 1,10,100,1000...)
	private static void ordenarPorDigito(int[] arreglo, int exponente) {
	    int tamaño = arreglo.length;
	    int[] salida = new int[tamaño];
	    int[] conteo = new int[10];

	    // cuenta las occurencias
	    for (int i = 0; i < tamaño; i++)
	        conteo[(arreglo[i] / exponente) % 10]++;

	    // acumulas las ocurrencias en el mismo vector
	    for (int i = 1; i < 10; i++)
	        conteo[i] += conteo[i - 1];

	    // semi ordeno el vector en base al vector conteo
	    for (int i = tamaño - 1; i >= 0; i--) {
	        int digito = (arreglo[i] / exponente) % 10;
	        salida[conteo[digito] - 1] = arreglo[i];
	        conteo[digito]--;
	    }

	    // copio mi vector semi ordenado al original
	    System.arraycopy(salida, 0, arreglo, 0, tamaño);
	}
	
	 public static int[] radixSort256(int[] arr) {
	        int n = arr.length;
	        int[] aux = new int[n];
	        int[][] mIndex = new int[4][256]; // histogramas por byte

	        /// Generar histogramas
	        for (int value : arr) {
	            int u = value; 				//agarro un numero de 4 bytes
	            for (int j = 0; j < 4; j++) {	//procedo a analizar byte por byte
	                mIndex[j][u & 0xFF]++;   //0xFF=256 y operecion and
	                u >>>= 8; // shifteo ,proceso equivalente a decir 0x1F2A -> 0x1F
	            }
	        }

	        ///lo mismo que en base 10 , acumulo por filo
	        for (int j = 0; j < 4; j++) {
	            int m = 0;
	            for (int i = 0; i < 256; i++) {
	                int nCount = mIndex[j][i];
	                mIndex[j][i] = m;
	                m += nCount;
	            }
	        }

	        /// Ordeno por cada byte (LSD → MSD) osea del menos significativo al mas significativo byte
	        int[] a = arr;
	        int[] b = aux;

	        for (int j = 0; j < 4; j++) {		//dado que un entero tiene 4 bytes
	            for (int i = 0; i < n; i++) {	//recorro toda la fila
	                int u = a[i];						//me guardo el numero entero
	                int m = (u >>> (j << 3)) & 0xFF;	//obtengo el byte que que necesito del numero	
	                b[mIndex[j][m]++] = u;				//re posiciono ese numero en mi vector b
	            }
	            // intercambiar referencias osea cada fila obtenida, me la guardo para el siguiente
	            int[] temp = a;	//temp solo sirve para guarda el vector
	            a = b;		//lo que tenia en b, guardo en a;
	            b = temp;	//lo que tenia en a, lo guardo en b
	        }

	        /// Si el arreglo ordenado quedó en 'aux', copiarlo a arr , en otra palabra lo que hay a , copiarlo al vector original
	        if (a != arr) {
	            System.arraycopy(a, 0, arr, 0, n);
	        }

	        return arr;
	    }
}

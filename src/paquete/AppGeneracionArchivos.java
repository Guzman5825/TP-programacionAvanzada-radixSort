package paquete;

public class AppGeneracionArchivos {

		///esto es para generar y leer los archivos de pruebas
    public static void main(String[] args) {
    	ArchivoNumeros.generarArchivo("1000.in", 1_000);
    	ArchivoNumeros.generarArchivo("10000.in", 10_000);
    	ArchivoNumeros.generarArchivo("100000.in", 100_000); 
    	ArchivoNumeros.generarArchivo("1000000.in", 1_000_000);
    	ArchivoNumeros.generarArchivo("10000000.in", 10_000_000);
    	
    	
    	int[] numeros = ArchivoNumeros.leerNumeros("1000.in");
        System.out.println("Cantidad de números leídos: " + numeros.length);
        //imprime los primeros 10 para comprobar
        for (int i = 0; i < Math.min(10, numeros.length); i++) 
            System.out.print(numeros[i] + " ");
        System.out.println("Se ha terminado de generar los archivos de prueba");
    
    }
    
}

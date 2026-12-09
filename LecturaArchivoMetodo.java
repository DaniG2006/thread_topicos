/* Esta Clase Ejecuta la lectura de archivos diferentes
Utiliza el parametro de HiloLecturaArchivo como la clase hija de esta*/
import java.io.*;
class LecturaArchivoMetodo 
{
    static String concatenado ="";      // La variable a usar por cada metodo
    static String cadena="";
    void LeerArchivo (String Archivo)  
     {
	try
	{
	    Thread.sleep(1000);
	    try
	    {
		 	String cadena;
		 	FileReader obj1 = new FileReader(Archivo);
		 	BufferedReader obj2 = new BufferedReader(obj1);
		 	cadena = obj2.readLine(); // Caracteres del Archivo.TXT a cadena            
		 	obj2.close();   
		 	concatenado +=cadena+"\n";
	    }
	    catch(Exception e)
	    {
			System.out.println("Excepcion "+e);
	    }
	}            
	catch(InterruptedException e2)
	{
	    System.out.println("Excepcion "+e2);
	}
   } 
   // metodo que imprime el valor concatenado
   synchronized void ImprimeArchivo()
   {
       System.out.println("(Hilo1 E Hilo5)El archivos leido, contiene :\n"+concatenado);
   }
   synchronized void Captura()
    {
	try          
	{
	    byte datos[]=new byte[15];
	    System.out.println();
	    System.out.println("Teclea alguna Palabra: ");
	    System.in.read(datos);
	    for (int i=0;i<datos.length;i++)
	    {
			cadena+=(char)datos[i]; 
	   	 }
	    System.out.println("(Hilo2)La cadena que escribiste es: \t"+cadena);
	 }   
	 catch(java.io.IOException exc)
	 {
	    System.out.println("Excepcion"); 
	 }
    } 
 synchronized void Ciclo()
 {
	      for (int i = 1 ; i <= 3 ; i++)
		    System.out.println("Hilo:" + i);
		  System.out.println("Termina (Hilo3)");
		  System.out.println();
 }
 }
    
 

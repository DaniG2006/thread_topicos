public class Secuencia {
    public static void main(String[] args) 
    {
        Secuencia obj = new Secuencia();
        obj.ciclo(10);
        obj.dormir();
        obj.ciclo(20);
        obj.dormir();
        System.out.println("He Terminado");
    }

    //Este metodo ejecuta el ciclo desde 1 hasta n(10 0 20)
    public void ciclo(int valor)
    {
        int n = valor;
        System.out.println("Iniciando ciclo de 1 hasta " + n);
        for(int i=1; i<=n; i++)
        {
            System.out.println("Valor de i: " + i);
        }
    }

    //Dormir al Proceso mediante Theread.sleep
    public void dormir()
    {
        System.out.println("A Dormir ");
        try
        {
            Thread.sleep(5000);
        }
        catch(InterruptedException e)
        {
            System.out.println("Algo anduvo Mal");
            Thread.currentThread().interrupt();
        }
        System.out.println("Despertando");
    }
}
class HilosPruebaAtributos implements Runnable
{
  Thread nombrehilo;
  HilosPruebaAtributos(String nombre)
    {
        nombrehilo = new Thread(this, nombre);
        System.out.println("Se manda llamar el Subproceso principal");
        nombrehilo.start();
    } 
  
public void run()
{
    int i=0;
    System.out.println("Subproceso : "+nombrehilo.getName() + " Antes del ciclo. Proridad : " + nombrehilo.getPriority());
    for (i=0; i<5; i++)
    {
        System.out.println("Hilo" + i);
        try
        {
            Thread.sleep(1000);
            System.out.println("Subproceso : "+nombrehilo.getName() + " Ya desperto, Proridad : " + nombrehilo.getPriority());
        }
        catch (InterruptedException e)
        {
            System.out.println("Interrumpido en Hilo");
            Thread.currentThread().interrupt();
        }
    }
    System.out.println("Termina Hilo");
}

    public void main(String args[])
    {
        HilosPruebaAtributos obj = new HilosPruebaAtributos("HILO");
        System.out.println("Inicia Proceso Main");
        for (int i=0; i<10; i++)
        {
            System.out.println("Main " + i);
            if (obj.nombrehilo.isAlive())
            {
                System.out.println("El HILO esta vivo");
            }
            else
            {
                System.out.println("El HILO ha muerto");
            }
            System.out.println();
            System.out.println("Proceso Main");
        }
    }

}
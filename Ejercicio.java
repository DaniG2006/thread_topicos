class Ejercicio implements Runnable
{
    public Thread hilo;
    private final String n_hilo;
    public Ejercicio (String nombrehilo)
    {
        hilo = new Thread(this, nombrehilo);
        n_hilo = nombrehilo;
        System.out.println("Comienza " + hilo.getName() + " Iniciando");
        hilo.start();
    }
    @Override
    public void run()
    {
        try
        {
            if(hilo.getName().equals("Sub_Proceso1"))
            {
                for(int i = 0; i <= 15; i++)
                {
                    System.out.println("Hilo1: " + i);
                    Thread.sleep(1000);
                    System.out.println("Terminando Hilo1");
                }
            }
            else if(hilo.getName().equals("Sub_Proceso2"))
            {
                for(int i = 0; i <= 10; i++)
                {
                    System.out.println("Hilo2: " + i);
                    Thread.sleep(500);
                    System.out.println("Terminando Hilo2");
                }
            }
            else if(hilo.getName().equals("Sub_Proceso3"))
            {
                for(int i = 0; i <= 5; i++)
                {
                    System.out.println("Hilo3: " + i);
                    Thread.sleep(250);
                    System.out.println("Terminando Hilo3");
                }
            }
        }
            catch (InterruptedException e)
            {
                System.out.println("Interrupcion en hilo " + hilo.getName() + " " + e);
            }
        }
   public static void main(String args[])
   {
        Ejercicio ob1 = new Ejercicio("Sub_Proceso1");
        Ejercicio ob2 = new Ejercicio("Sub_Proceso2");
        Ejercicio ob3 = new Ejercicio("Sub_Proceso3");

        ob1.hilo.setPriority(Thread.NORM_PRIORITY);
        ob2.hilo.setPriority(Thread.MIN_PRIORITY);
        ob3.hilo.setPriority(Thread.MAX_PRIORITY);

        try
        {
            ob1.hilo.join();
            ob2.hilo.join();
            ob3.hilo.join();
        }

        catch (InterruptedException e)
        {
            System.out.println("Interrupcion en el main");
        }
        System.out.println("Termina main");
    }
}
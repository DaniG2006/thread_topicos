class AHilo implements Runnable
{
    public void run()
    {
        String nombre = Thread.currentThread().getName();
        System.out.println("Iniciando: " + nombre);
        int i=0;
        for (i=0; i<5; i++)
        {
            System.out.println(nombre + " - Iteracion " + i);
            try
            {
                System.out.println("Subproceso : "+nombre + " Durante el ciclo. Proridad : " + Thread.currentThread().getPriority());
                Thread.sleep(1000);
            }
            catch (InterruptedException e)
            {
                System.out.println(nombre + " interrumpido");
                Thread.currentThread().interrupt();
            }
            System.out.println(nombre + " terminado");
        }
    }

    public static void main(String args[])
    {
        AHilo hilo = new AHilo();
        
        // 创建多个线程
        Thread t1 = new Thread(hilo, "Hilo-1");
        Thread t2 = new Thread(hilo, "Hilo-2");
        Thread t3 = new Thread(hilo, "Hilo-3");
        
        // 同时启动所有线程
        t1.start();
        t2.start();
        t3.start();
        
        System.out.println("Se manda llamar el Subproceso principal");
        System.out.println("Proceso main");
        for (int i=0; i<10; i++)
        {
            System.out.println("Main " + i);
            System.out.println("Proceso Main");
            if (t1.isAlive())
            {
                System.out.println("El HILO 1 esta vivo");
            }
            else
            {
                System.out.println("El HILO 1 ha muerto");
            }
        }
    }
       }

/*  CLASE QUE GENERA 4 HILOS */
class PrioridadHilo implements Runnable
{
    public Thread hilo;
    String n_hilo;
    // Este es el metodo constructor
    PrioridadHilo (String nombrehilo)
    {
	hilo = new Thread (this, nombrehilo);
	n_hilo = nombrehilo; //almacena el nombre del hilo
	hilo.start ();
    }
    // AQUI SE DEBE PONER LO QUE HACEN LOS HILOS
    public void run ()
    {
	int i;
	System.out.println ("Comienza " + hilo.getName ()
		 + " metodo run()");
	try
	{
	    System.out.println ("A dormir " + hilo.getName ());
	    Thread.sleep (5000); // A dormir
	}
	catch (InterruptedException e)
	{
	    System.out.println ("Interrupcion en hilo");
	}
	System.out.println ("Terminando " + hilo.getName ());
    }
    public static void main (String a [])
    {
	PrioridadHilo o1 = new PrioridadHilo ("Sub_PROCESO1");
	PrioridadHilo o2 = new PrioridadHilo ("Sub_PROCESO2");
	PrioridadHilo o3 = new PrioridadHilo ("Sub_PROCESO3");
	PrioridadHilo o4 = new PrioridadHilo ("Sub_PROCESO4");
	// el CPU les asigna mas tiempo
	o1.hilo.setPriority (Thread.NORM_PRIORITY);
	o2.hilo.setPriority (Thread.MIN_PRIORITY);
	o3.hilo.setPriority (Thread.NORM_PRIORITY);
	o4.hilo.setPriority (Thread.MAX_PRIORITY);
	try
	{
	    //Join: para que termine los subprocesos antes que el main
	    o1.hilo.join ();
	    o2.hilo.join ();
	    o3.hilo.join ();
	    o4.hilo.join ();
	}
	catch (InterruptedException e)
	{
	    System.out.println ("Interrupcion en el main");
	}
	System.out.println ("Termina main");
    }
}


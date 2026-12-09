class PrioridadHilos implements Runnable {
    public Thread hilo;
    String n_hilo;

    PrioridadHilos(String nombrehilo){
        hilo = new Thread(this, nombrehilo);
        n_hilo = nombrehilo;
        hilo.start();
    }
    
    @Override
    public void run(){
        System.out.println("Comienza " + hilo.getName() + " metodo run()");
        try{
            Thread.sleep(1000);
        }
        catch (InterruptedException e){
            System.out.println("Interrupcion en hilo " + e);
        }
        System.out.println("Terminando " + hilo.getName());
    }
    public static void main(String args[]){
            PrioridadHilos hilo1 = new PrioridadHilos("Sub_Proceso1");
            PrioridadHilos hilo2 = new PrioridadHilos("Sub_Proceso2");
            PrioridadHilos hilo3 = new PrioridadHilos("Sub_Proceso3");
            PrioridadHilos hilo4 = new PrioridadHilos("Sub_Proceso4");

            hilo1.hilo.setPriority(Thread.NORM_PRIORITY);
            hilo2.hilo.setPriority(Thread.MIN_PRIORITY);
            hilo3.hilo.setPriority(Thread.NORM_PRIORITY);
            hilo4.hilo.setPriority(Thread.MAX_PRIORITY);

            try
            {
                hilo1.hilo.join();
                hilo2.hilo.join();
                hilo3.hilo.join();
                hilo4.hilo.join();
            }
            catch (InterruptedException e)
            {
                System.out.println("Interrupcion en el main");
            }
            System.out.println("Termina main");
    }
}

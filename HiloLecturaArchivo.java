class HiloLecturaArchivo implements Runnable {
        public Thread Hilo;
        String n_hilo;
        static LecturaArchivoMetodo obj = new LecturaArchivoMetodo();
        HiloLecturaArchivo(String n_hilo) {
            Hilo = new Thread(this, n_hilo);
            n_hilo = n_hilo;
            System.out.println("Comienza en hilo de Nombre: " + Hilo.getName());
            Hilo.start();
        }
        public void run() {
            synchronized (obj) {
                if (n_hilo.equals("Hilo1")) {
                    obj.LeerArchivo("ArchivoALeer.txt");
                } else if (n_hilo.equals("Hilo2")) {
                    obj.Captura();
                } else if (n_hilo.equals("Hilo3")) {
                    obj.Ciclo();
                }
                 else if (n_hilo.equals("Hilo4")) {
                    try
                    {
                        Thread.sleep (1500);
                        if (Hilo.isAlive())
                        {
                            System.out.println("El Hilo4 esta vivo");
                            System.out.println("DaniG");
                            System.out.println("El Hilo tiene como prioridad: " + Hilo.getPriority());
                            System.out.println("Termina (Hilo4)\n");
                        }
                    }
                    catch (InterruptedException e)
                    {
                       System.out.println("El Hilo4 fue interrumpido");
                    }
                    if (n_hilo.equals("Hilo5")) {
                        obj.ImprimirArchivo();
                    }
            }
            public static void main(String args[]) {
                HiloLecturaArchivo h1 = new HiloLecturaArchivo("Hilo1");
                HiloLecturaArchivo h2 = new HiloLecturaArchivo("Hilo2");
                HiloLecturaArchivo h3 = new HiloLecturaArchivo("Hilo3");
                HiloLecturaArchivo h4 = new HiloLecturaArchivo("Hilo4");
                HiloLecturaArchivo h5 = new HiloLecturaArchivo("Hilo5");
                h4.Hilo.setPriority(Thread.MIN_PRIORITY);
                try
                {
                    h1.Hilo.join();
                    h2.Hilo.join();
                    h3.Hilo.join();
                    h4.Hilo.join();
                    h5.Hilo.join();
                }
                catch (InterruptedException e)
                {
                    System.out.println("Hilo principal interrumpido");
                }
                System.out.println("Termina el hilo principal");
            }
        }

    
}

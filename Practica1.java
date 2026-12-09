// Práctica 1: Dos hilos con ciclo 1-10, prioridad y tiempo de dormir aleatorio

public class Practica1 {

    static class Hilo extends Thread {
        private final String nombreHilo;

        public Hilo(String nombre, int prioridad) {
            super(nombre);
            this.nombreHilo = nombre;
            setPriority(prioridad);
        }

        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                long tiempoSleep = (long) (Math.random() * 1000); // 0 - 999 ms
                System.out.printf("[%s] Iteración: %d | Prioridad: %d | Tiempo de dormir: %d ms%n",
                        nombreHilo, i, getPriority(), tiempoSleep);
                try {
                    Thread.sleep(tiempoSleep);
                } catch (InterruptedException e) {
                    System.out.println(nombreHilo + " fue interrumpido.");
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("[" + nombreHilo + "] Ha terminado.");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // PrimerHilo: prioridad 1 (MIN_PRIORITY)
        Hilo primerHilo = new Hilo("PrimerHilo", Thread.MIN_PRIORITY);

        // SegundoHilo: prioridad 10 (MAX_PRIORITY)
        Hilo segundoHilo = new Hilo("SegundoHilo", Thread.MAX_PRIORITY);

        primerHilo.start();
        segundoHilo.start();

        primerHilo.join();
        segundoHilo.join();

        System.out.println("\nAmbos hilos han finalizado.");
    }
}
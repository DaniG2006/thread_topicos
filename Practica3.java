import java.util.concurrent.atomic.AtomicInteger;

public class Practica3 {

    // Contador compartido para saber en qué lugar terminó cada hebra
    private static final AtomicInteger lugarDeTermino = new AtomicInteger(0);

    static class Hebra extends Thread {
        private final long pausaMs;

        public Hebra(String nombre, int prioridad, long pausaMs) {
            super(nombre);
            setPriority(prioridad);
            this.pausaMs = pausaMs;
        }

        @Override
        public void run() {
            for (int i = 1; i <= 7; i++) {
                System.out.println("[" + getName() + "] Ciclo: " + i);
                try {
                    Thread.sleep(pausaMs);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            int lugar = lugarDeTermino.incrementAndGet();
            System.out.println(">>> [" + getName() + "] TERMINÓ el ciclo 1-7 en el lugar #" + lugar);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Hebra1: la más lenta y de menor prioridad -> termina 4.ª
        Hebra hebra1 = new Hebra("Hebra1", Thread.MIN_PRIORITY, 400);
        // Hebra2 -> termina 3.ª
        Hebra hebra2 = new Hebra("Hebra2", 4, 300);
        // Hebra3 -> termina 2.ª
        Hebra hebra3 = new Hebra("Hebra3", 7, 200);
        // Hebra4: la más rápida y de mayor prioridad -> termina 1.ª
        Hebra hebra4 = new Hebra("Hebra4", Thread.MAX_PRIORITY, 100);

        hebra1.start();
        hebra2.start();
        hebra3.start();
        hebra4.start();

        hebra1.join();
        hebra2.join();
        hebra3.join();
        hebra4.join();

        System.out.println("\nTodas las hebras han finalizado.");
    }
}

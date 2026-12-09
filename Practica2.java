// Práctica 2: Tres hilos - Sub1 (ciclo 1-15), Sub2 (en ejecución), Sub3 (captura una palabra)

import java.util.Scanner;

public class Practica2 {

    // Sub1: Realiza un ciclo del 1 al 15
    static class Sub1 extends Thread {
        public Sub1() {
            super("Sub1");
        }

        @Override
        public void run() {
            for (int i = 1; i <= 15; i++) {
                System.out.println("[Sub1] Ciclo: " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    // Sub2: Se mantiene en ejecución con un bucle infinito (hasta que se interrumpa)
    static class Sub2 extends Thread {
        private volatile boolean activo = true;

        public Sub2() {
            super("Sub2");
            setDaemon(false); // Aseguramos que no sea daemon para que isAlive() sea true
        }

        public void detener() {
            activo = false;
            interrupt();
        }

        @Override
        public void run() {
            System.out.println("[Sub2] En ejecución: " + isAlive());
            while (activo && !isInterrupted()) {
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            System.out.println("[Sub2] Finalizando.");
        }
    }

    // Sub3: Captura una palabra ingresada por el usuario
    static class Sub3 extends Thread {
        private String palabraCapturada = "";

        public Sub3() {
            super("Sub3");
        }

        public String getPalabraCapturada() {
            return palabraCapturada;
        }

        @Override
        public void run() {
            Scanner scanner = new Scanner(System.in);
            System.out.print("[Sub3] Ingresa una palabra: ");
            palabraCapturada = scanner.nextLine().trim();
            System.out.println("[Sub3] Palabra capturada: " + palabraCapturada);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Sub1 sub1 = new Sub1();
        Sub2 sub2 = new Sub2();
        Sub3 sub3 = new Sub3();

        sub1.start();
        sub2.start();
        sub3.start();

        // Esperar a que Sub1 y Sub3 terminen
        sub1.join();
        sub3.join();

        // Verificar si Sub2 está en ejecución
        System.out.println("\n¿Sub2 en ejecución? " + sub2.isAlive());

        // Detener Sub2 después de obtener el resultado
        sub2.detener();
        sub2.join();

        System.out.println("\n--- Resultados ---");
        System.out.println("Sub1: Completó ciclo 1-15");
        System.out.println("Sub2: Estuvo en ejecución (true) mientras corría");
        System.out.println("Sub3: Palabra capturada -> \"" + sub3.getPalabraCapturada() + "\"");
    }
}

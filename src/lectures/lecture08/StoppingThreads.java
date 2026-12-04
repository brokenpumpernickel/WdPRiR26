package lectures.lecture08;

import lectures.lecture04.Helpers;

public class StoppingThreads {
    public static class MyThread extends Thread {
        @Override
        public void run() {
            try {
                while(!isInterrupted()) {
                    System.out.println(calculate());
                    sleep(1000);
                }
            } catch (InterruptedException e) {
                interrupt();
            } finally {
                cleanup();
            }
            System.out.println("I'm closing!");
        }

        public double calculate() {
            return Helpers.fibon(48);
        }

        public void cleanup() {
            System.out.println("Cleanup!");
        }
    }

    static void main() throws InterruptedException {
        MyThread t = new MyThread();
        t.start();

        Thread.sleep(1000);

        t.interrupt();
        t.join();
    }
}

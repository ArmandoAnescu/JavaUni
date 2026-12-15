package es1lab08;

import java.util.concurrent.atomic.AtomicBoolean;

public class MyThread implements Runnable {
    private Thread worker;
    private final AtomicBoolean running = new AtomicBoolean(true);
    public int id;

    public MyThread(int id) {
        this.id = id;
    }

    public void start() {
        worker = new Thread(this);
        worker.start();
    }

    public void stop() {
        running.set(false);
    }

    public void run() {
        while (running.get()) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Thread interrupted");
            }
            System.out.println("Thread id: " + this.id + " status:running...");
        }
    }

}

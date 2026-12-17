package esprova;

import java.util.concurrent.atomic.AtomicBoolean;

public class WorkerThread implements Runnable {
    private Thread t;
    private final AtomicBoolean running = new AtomicBoolean(false);
    public WorkerThread(){

    }
    public void start() {
        t = new Thread(this);
        t.start();
    }

    public void stop() {
        // Modifica solo il flag: il thread terminerà al prossimo controllo del while
        running.set(false);
    }

    @Override
    public void run(){
       running.set(true);
        while (running.get()) {
            System.out.println("[Worker ID: " + t.threadId() + "] In esecuzione...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("[Worker ID: " + t.threadId() + "] Terminato (verifica periodica).");
    }

    public long getThreadId(){
        return t.threadId();
    }
}

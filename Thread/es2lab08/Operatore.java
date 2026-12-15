package es2lab08;

public class Operatore implements Runnable {
    private Thread operatThread;
    Magazzino m;

    public Operatore(Magazzino m) {
        this.m = m;
    }

    public void start() {
        operatThread = new Thread(this);
        operatThread.start();
    }

    public void join() throws InterruptedException {
        operatThread.join();
    }

    @Override
    public void run() {
        try {
            m.addOggetto("bulloni");
            Thread.sleep(500);
            m.addQt("bulloni", 1000);
            Thread.sleep(500);

            m.redQt("bulloni", 500);
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }

    }
}

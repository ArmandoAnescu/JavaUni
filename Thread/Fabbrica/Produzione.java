package Fabbrica;

import java.util.concurrent.atomic.AtomicInteger;

public class Produzione{
    private final AtomicInteger contaProdotti= new AtomicInteger(0);

    public synchronized void incremento(){
        if (Math.random() < 0.25) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        contaProdotti.incrementAndGet();
    }

    public void stampaProduzione(){
        System.out.println("Prodoti creati: "+contaProdotti);
    }
}

package esmonitor;

import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

public class Monitor implements Runnable {
    private final AtomicBoolean running = new AtomicBoolean(false);
    private ThreadLoad t = null;

    public void run(){
        running.set(true);
        final Random random = new Random();
        while (running.get()) {
            try{
                final int threadId = random.nextInt(10);
                final double cpuLoad = random.nextDouble() * 100;
                t.setThreadLoad(threadId,cpuLoad);
                Thread.sleep(200);
            }catch(InterruptedException e){

            }   
        }
    }

    public void stop() {
        if (running.get()) 
            running.set(false);
    }

    public void start() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'start'");
    }
}

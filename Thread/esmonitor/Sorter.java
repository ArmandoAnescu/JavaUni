package esmonitor;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.PipedOutputStream;
import java.util.concurrent.atomic.AtomicBoolean;

public class Sorter implements Runnable {
    PipedOutputStream pos;
    BufferedWriter bw;
    Thread t;
    private ThreadLoad tl = null;
    final private AtomicBoolean running = new AtomicBoolean(false);

    public Sorter(ThreadLoad tl, PipedOutputStream pop) {
        this.tl = tl;
        this.pos = pop;
    }

    public void run() {
        running.set(true);
        while (running.get()) {
            try {
                Integer ti = tl.getMaximumThreadId();
                if (ti == null) {
                    Thread.sleep(150);
                    continue;
                }
                Double cpuLoad = tl.getCpuLoad(ti);
                if (cpuLoad == null) {
                    Thread.sleep(150);
                    continue;
                }

                String result = "Thread " + ti + " con cpuLoad: " + cpuLoad;
                bw.write(result);
                bw.newLine();
                bw.flush();

                Thread.sleep(150);
            } catch (InterruptedException | IOException ee) {
            }

        }

    }

    public void stop() {
        if (running.get())
            running.set(false);
    }
}
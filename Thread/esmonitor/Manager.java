package esmonitor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PipedInputStream;

public class Manager extends Thread {
    PipedInputStream pip;
    BufferedReader br;
    private Monitor monitor = null;
    private Sorter sorter = null;

    public Manager(Monitor monitor, Sorter sorter, PipedInputStream pip) {
        this.monitor = monitor;
        this.sorter = sorter;
        this.pip = pip;
    }

    public void run() {
        int i = 0;
        br = new BufferedReader(new InputStreamReader(pip));
        while (i < 10) {
            try {
                String result = br.readLine();
                System.out.println(result);

            } catch (IOException e) {
            }
            i++;
        }
        monitor.stop();
        sorter.stop();
    }
}

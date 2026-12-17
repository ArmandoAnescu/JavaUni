package esmonitor;

import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class Gestione {
    public static void main(String[] args) {
        Monitor m = new Monitor();
        Thread tmonitor= new Thread(m);
        ThreadLoad tl= new ThreadLoad();

        PipedInputStream pip= new PipedInputStream();
        try{
            PipedOutputStream pop = new PipedOutputStream(pip);
            Sorter sort= new Sorter(tl, pop);
            Thread tsorter= new Thread(sort);
            Manager manager= new Manager(m, sort, pip);
            tsorter.start();
            manager.start();
            tmonitor.start();
        }catch(IOException e){
            e.printStackTrace();
            System.err.println("impossible to create piped stream");
            System.exit(-1);
        }
    }
}

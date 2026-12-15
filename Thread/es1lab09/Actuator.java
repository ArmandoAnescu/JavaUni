import java.io.DataInputStream;
import java.io.PipedInputStream;

public class Actuator extends Thread {
    private PipedInputStream pis;
    private float targetTemp;

    public Actuator(PipedInputStream pis,float temp){
        this.pis=pis;
        this.targetTemp=temp;
    }

    public void run(){
        try {
            DataInputStream dis= new DataInputStream(pis);
            while (true) {
                float temp=dis.readFloat();
                System.out.println("Temperatura: "+temp);
                if (temp<targetTemp) {
                    System.out.println("Accendere il riscaldamento");
                }
            }
        } catch (Exception e) {
            // TODO: handle exception
            System.err.println("Actuator:error when reading from sensor");
            e.printStackTrace();
        }
    }
}

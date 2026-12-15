import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Gestione {
    public static void main(String[] args) {
        InputStreamReader isr= new InputStreamReader(System.in);
        BufferedReader stdin=new BufferedReader(isr);
        float temperature=0;
        System.out.println("Inserisci la temp desiderata");
        String strTemp="";
        try{
            strTemp=stdin.readLine();
        }catch(IOException e){
            System.err.println("Exception when readin form stdin");
        }

         try {
            temperature = Float.parseFloat(strTemp);
        } catch(NumberFormatException e) {
            System.err.println("Il valore di temperatura inserito non è un numero valido");
            System.exit(-1);
        }

        // creo il canale di comunicazione tra Sensor e Actuator
                PipedInputStream pis = new PipedInputStream();
                PipedOutputStream pos = null;
                try {
                    pos = new PipedOutputStream(pis);
                } catch(IOException ioe) {
                    System.err.println("Impossible to create a PipedOutputStream");
                    System.exit(-3);
                }
         // Creo Sensor e Actuator
        
                Sensor sensor = new Sensor(pos);
                sensor.start();
        
                Actuator actuator = new Actuator(pis, temperature);
                actuator.start();
    }
}

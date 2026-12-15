package es2lab08;

import java.util.HashMap;
import java.util.Map;

public class Magazzino {
    Map<String, Integer> oggetti = new HashMap<>();

    public Magazzino() {

    }

    public boolean checkOggetto(String name) {
        return oggetti.containsKey(name);
    }

    public synchronized void addOggetto(String name) {
        if (!checkOggetto(name)) {
            oggetti.put(name, 0);
        } else {
            System.out.println("Oggetto già presente");
        }
    }

    public synchronized void addQt(String name, int val) {
        int currentVal = oggetti.get(name);
        currentVal += val;
        oggetti.put(name, currentVal);
    }

    public synchronized void redQt(String name, int val) {
        int currentVal = oggetti.get(name);
        if (currentVal >= val) {
            currentVal -= val;
        } else {
            currentVal = 0;
        }
        oggetti.put(name, currentVal);
    }

    

    public String toString(){
        return String.format("%s", oggetti);
    }
}

package esrirscond;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Magazzino {
    Map<String, Integer> oggetti = new HashMap<>();

    public Magazzino() {

    }

    private void simulaAzione() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // 1) Verifica se esiste un tipo di oggetto (500 ms)
    public synchronized boolean search(String name) {
        simulaAzione();
        return oggetti.containsKey(name);
    }

    // 2) Crea un nuovo tipo di oggetto con quantità iniziale 0 (500 ms)
    public synchronized void addOggetto(String name) {
        simulaAzione();
        // Controllo atomico dentro lo stesso blocco synchronized
        if (!oggetti.containsKey(name)) {
            oggetti.put(name, 0);
            System.out.println("[" + Thread.currentThread().getName() + "] Creato oggetto: " + name);
        } else {
            System.out.println("[" + Thread.currentThread().getName() + "] Oggetto '" + name + "' già presente.");
        }
    }

    // 3a) Aggiunge quantità all'oggetto (500 ms)
    public synchronized void addQuantity(String name, int val) {
        simulaAzione();
        if (!oggetti.containsKey(name)) {
            System.out.println("[" + Thread.currentThread().getName() + "] Impossibile aggiungere: '" + name + "' non esiste.");
            return;
        }
        int currentVal = oggetti.get(name);
        currentVal += val;
        oggetti.put(name, currentVal);
        System.out.println("[" + Thread.currentThread().getName() + "] Aggiunti " + val + " a " + name + " -> Totale: " + currentVal);
    }

    // 3b) Rimuove quantità all'oggetto (500 ms)
    public synchronized void removeQuantity(String name, int val) {
        simulaAzione();
        if (!oggetti.containsKey(name)) {
            System.out.println("[" + Thread.currentThread().getName() + "] Impossibile rimuovere: '" + name + "' non esiste.");
            return;
        }
        int currentVal = oggetti.get(name);
        currentVal -= val;
        if (currentVal < 0) {
            currentVal = 0;
        }
        oggetti.put(name, currentVal);
        System.out.println("[" + Thread.currentThread().getName() + "] Rimossi " + val + " da " + name + " -> Totale: " + currentVal);
    }

    // Metodo di utilità per stampare lo stato finale del magazzino
    public synchronized Map<String, Integer> getInventario() {
        return Collections.unmodifiableMap(new HashMap<>(oggetti));
    }
}

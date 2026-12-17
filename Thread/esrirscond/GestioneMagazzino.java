package esrirscond;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GestioneMagazzino {
   public static void main(String[] args) {
        int n = (args.length > 0) ? Integer.parseInt(args[0]) : 5;
        Magazzino magazzino = new Magazzino();
        List<Thread> threads = new ArrayList<>();

        System.out.println("=== Avvio di " + n + " operatori concorrenti ===");

        // Creazione e avvio concorrente degli N operatori
        for (int i = 1; i <= n; i++) {
            Operatore op = new Operatore(magazzino, "bulloni");
            Thread t = new Thread(op, "Operatore-" + i);
            threads.add(t);
            t.start();
        }

        // Attesa del completamento di tutti gli operatori
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Main interrotto durante l'attesa di " + t.getName());
            }
        }

        // Stampa riepilogo finale
        System.out.println("\n=== STATO FINALE DEL MAGAZZINO ===");
        Map<String, Integer> inventario = magazzino.getInventario();
        if (inventario.isEmpty()) {
            System.out.println("Il magazzino è vuoto.");
        } else {
            inventario.forEach((oggetto, quantita) ->
                System.out.println("Oggetto: " + oggetto + " | Quantità finale: " + quantita)
            );
        }
        System.out.println("Valore atteso per 'bulloni': " + (n * 500));
    }
}

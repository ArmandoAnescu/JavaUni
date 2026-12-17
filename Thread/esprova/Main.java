package esprova;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Uso: java GestoreThread <N> [modalita: 1=periodica, 2=interrupt]");
            return;
        }

        int n;
        try {
            n = Integer.parseInt(args[0]);
            if (n <= 0)
                throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.err.println("Errore: N deve essere un intero positivo.");
            return;
        }
        // Mappa <ThreadID, Worker> per trovare rapidamente il thread da fermare
        Map<Long, Object> workers = new HashMap<>();

        System.out.println("=== Creazione di " + n + " thread");

        for (int i = 0; i < n; i++) {
            WorkerThread w = new WorkerThread();
            w.start();
            workers.put(w.getThreadId(), w);
            System.out.println("Creato Thread con ID: " + w.getThreadId());
        }
        // Lettura continua da stdin
        try (Scanner scanner = new Scanner(System.in)) {
            while (!workers.isEmpty()) {
                System.out.println("\nThread attivi: " + workers.keySet());
                System.out.print("Inserisci l'ID del Thread da terminare (-1 per uscire): ");

                if (!scanner.hasNextLong()) {
                    System.out.println("Input non valido. Inserisci un numero intero (ID).");
                    scanner.next(); // Scarta token non numerico
                    continue;
                }

                long targetId = scanner.nextLong();

                if (targetId == -1) {
                    System.out.println("Arresto di tutti i thread rimanenti...");
                    workers.values().forEach(Main::fermaWorker);
                    workers.clear();
                    break;
                }

                Object targetWorker = workers.remove(targetId);
                if (targetWorker != null) {
                    System.out.println("Invio richiesta di terminazione al Thread ID " + targetId + "...");
                    fermaWorker(targetWorker);
                } else {
                    System.out.println("Nessun thread attivo trovato con ID: " + targetId);
                }
            }
        }

        System.out.println("Tutti i thread sono stati terminati. Uscita dal main.");
    }
    private static void fermaWorker(Object worker) {
        if (worker instanceof WorkerThread wp) {
            wp.stop();
        }
    }
}

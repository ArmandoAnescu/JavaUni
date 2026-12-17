package esrirscond;

public class Operatore implements Runnable {
    private final Magazzino magazzino;
    private final String nomeArticolo;

    public Operatore(Magazzino magazzino, String nomeArticolo) {
        this.magazzino = magazzino;
        this.nomeArticolo = nomeArticolo;
    }

    @Override
    public void run() {
        String idOp = Thread.currentThread().getName();
        System.out.println("[" + idOp + "] Inizio operazioni su '" + nomeArticolo + "'");

        // 1. Verifica esistenza
        if (!magazzino.search(nomeArticolo)) {
            // 2. Creazione se non esiste
            magazzino.addOggetto(nomeArticolo);
        }

        // 3. Aggiunta di 1000 pezzi
        magazzino.addQuantity(nomeArticolo, 1000);

        // 4. Eliminazione di 500 pezzi
        magazzino.removeQuantity(nomeArticolo, 500);

        System.out.println("[" + idOp + "] Operazioni completate.");
    }
}
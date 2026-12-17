package Fabbrica;

public class GestioneMacchine {
    public static void main(String[] args) {
        Macchina macchine[] = new Macchina[10];
        Produzione prod = new Produzione();
        for (int i = 0; i < 10; i++) {
            macchine[i] = new Macchina(prod);
            macchine[i].start();
        }
        System.out.println("Attesa risultati...");
        for (Macchina m : macchine) {
            try {
                m.join();
            } catch (InterruptedException e) {

            }
        }
        prod.stampaProduzione();
    }
}

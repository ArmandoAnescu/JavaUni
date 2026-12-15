package es2lab08;

public class GestionMagazzino {
    public static void main(String[] args) throws InterruptedException {
        Magazzino m= new Magazzino();
        Operatore ops []= new Operatore[5];
        for (int i = 0; i < ops.length; i++) {
            ops[i] = new Operatore(m);
            ops[i].start();
        }

        // Aspetto che tutti i thread terminino
        for (Operatore operatore : ops) {
            operatore.join();
        }
        System.out.println(m.toString());
    }
}

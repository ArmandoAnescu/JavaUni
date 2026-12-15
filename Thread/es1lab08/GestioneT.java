package es1lab08;

import java.util.Scanner;

public class GestioneT {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Numero di thread da generare mancante");

        } else {
            int n = 0;
            try {
                n = Integer.parseInt(args[0]);
                if (n <= 0) {
                    throw new Exception("Inv. Number");
                }
            } catch (Exception e) {
                System.err.println("Non hai inserito un numero/ numero invalido");
            }
            MyThread thread[] = new MyThread[n];
            for (int i = 0; i < n; i++) {
                thread[i] = new MyThread(i);
                thread[i].start();
            }
            Scanner sc = new Scanner(System.in);
            int tid;
            System.out.println("Inserisci il pid del thread da terminare e/p -1 per uscire e terminarli tutti");
            while (true) {
                tid = sc.nextInt();
                if (tid == -1) {
                    for (MyThread t : thread) {
                        t.stop();
                    }
                    System.out.println("Terminati tutti i thread rimanenti");
                    break;
                } else if (tid < n) {
                    thread[tid].stop();
                    System.out.println("Terminato il thread con id: " + tid);
                } else {
                    System.out.println("Id non valido/introvato");
                }

            }
            sc.close();
        }
        System.out.println("Programma terminato");
    }
}

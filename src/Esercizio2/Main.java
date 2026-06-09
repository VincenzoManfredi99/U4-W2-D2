package Esercizio2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Seleziona il numero di elemnti del tuo gruppo: ");
        Random generatore = new Random();

        int lunghezza = scanner.nextInt();
        ArrayList<Integer> numeriOrdinati = new ArrayList<>();

        ArrayList<Integer> numeriDiscendenti = new ArrayList<>();

        ArrayList<Integer> numeriFiltrati = new ArrayList<>();


        for (int i = 0; i < lunghezza; i++) {
            int numeroCasuale = generatore.nextInt(101);
            numeriOrdinati.add(numeroCasuale);
        }
        Collections.sort(numeriOrdinati);
        System.out.println("Il tuo gruppo di numeri è : " + numeriOrdinati);

        numeriDiscendenti.addAll(numeriOrdinati);

        for (int i = numeriOrdinati.size() - 1; i >= 0; i--) {
            int nInvertito = numeriOrdinati.get(i);
            numeriDiscendenti.add(nInvertito);
        }
        System.out.println("Questo è il gruppo invertito: " + numeriDiscendenti);

        boolean pari = true;

        int i;

        if (pari == true) {
            i = 0;
        } else {
            i = 1;
        }

        for (; i < numeriOrdinati.size(); i += 2) {
            int nFiltrato = numeriOrdinati.get(i);
            numeriFiltrati.add(nFiltrato);
        }
        System.out.println("Il gruppo di numeri filtrato è: " + numeriFiltrati);
    }


}

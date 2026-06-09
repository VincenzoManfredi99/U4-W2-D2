package Esercizio1;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Set<String> paroleDistinte = new HashSet<>();
        Set<String> paroleDuplicate = new HashSet<>();

        System.out.println("Inserisci la grandezza della lista");
        int lunghezza = scanner.nextInt();

        for (int i = 0; i < lunghezza; i++) {

            System.out.println("Aggiungi la tua prola...");
            String parola = scanner.next();


            if (!paroleDistinte.add(parola)) {
                paroleDuplicate.add(parola);
            }
        }
        System.out.println("Le parole distinte sono: " + paroleDistinte);
        System.out.println("Le parole duplicate sono: " + paroleDuplicate);

    }
}

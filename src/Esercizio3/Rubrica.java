package Esercizio3;

import java.util.HashMap;
import java.util.Map;

public class Rubrica {
    Map<String, Integer> contatti;

    public Rubrica() {
        this.contatti = new HashMap<>();
    }

    public void AggiungiNumero(String nome, Integer telefono) {
        contatti.put(nome, telefono);
    }

    public void CancellaNumero(String nome) {
        contatti.remove(nome);
    }

    public void RicercaNome(String nome) {

        System.out.println("Il numero cercato è questo: " + contatti.get(nome));
    }

    public String RicercaNumero(Integer numero) {
        for (Map.Entry<String, Integer> coppia : contatti.entrySet()) {  //Map.Entry + quello che deve cercare nome variabile appena creata : per dire di cercare dentro contatti che permette cio con entrySet()
            if (coppia.getValue().equals(numero)) {  //si confronta il valore di ogni variabile coppia creata con il parametro inserito attrraverso equals
                System.out.println("Il nome del numero cercato è: " + coppia.getKey());
            } //Tutto questo metodo serve a confrontare tutti  valori al parametro fino a quando o si trova quell'uguaglianza o finisce l'array
        }
        return null;
    }

    public void StampaRubrica() {
        System.out.println("I tuoi contatti ora: ");
        System.out.println(contatti);
    }


}

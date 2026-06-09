package Esercizio3;


public class Main {
    public static void main(String[] args) {

        Rubrica miaRubrica = new Rubrica();

        System.out.println("Compila la tua rubrica: ");

        miaRubrica.AggiungiNumero("Peppino", 123);
        miaRubrica.AggiungiNumero("Mario", 456);
        miaRubrica.AggiungiNumero("Flavia", 789);
        miaRubrica.StampaRubrica();
        miaRubrica.RicercaNome("Flavia");
        String nomeCercato = miaRubrica.RicercaNumero(123);


    }
}

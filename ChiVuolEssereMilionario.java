package SupsiMiniProgetto1;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;

class Giocatore {
    String nome;
    int guadagno;

    Giocatore (String nome) {
        this.nome = (nome != null) ? nome : "Giocatore";
        this.guadagno = 0;
    }

    Giocatore(){
        this(null);
    }

    void aggiungiPunti (int numeroDomanda) {
        this.guadagno += 1000 * (numeroDomanda + 1);
    }
}

class Domanda {
    static Random rnd = new Random();

    final int NUMERI_LIVELLI = 3;

    int livello, rispostaCorretta;
    String domanda;
    String[] risposte;
    boolean posta;

    Domanda (int livello, String domanda, String[] risposte, int rispostaCorretta){
        this.livello = (!(livello < 0) && !(livello > 2)) ? livello : (int) (Math.random() * NUMERI_LIVELLI);
        this.domanda = (domanda != null) ? domanda : "Domanda";
        this.risposte = (risposte != null) ? risposte : new String[4];
        this.rispostaCorretta = (!(rispostaCorretta < 0) && !(rispostaCorretta > 3)) ? rispostaCorretta : 0;
        this.posta = false;
    }

    String stampaDomanda(){
        String domanda = "";
        domanda += this.domanda;
        domanda += "\nA) "+ risposte[0];
        domanda += "\nB) "+ risposte[1];
        domanda += "\nC) "+ risposte[2];
        domanda += "\nD) "+ risposte[3];
        return domanda;
    }

    boolean verificaRisposta (int scelta){
        if (this.rispostaCorretta == (scelta))
            return true;
        return false;
    }

    int getMaxLevel(){return NUMERI_LIVELLI;}

    int[] cinquanta (){
        int[] domandaCinquanta = new int[2];
        domandaCinquanta[0] = this.rispostaCorretta;
        do{
            domandaCinquanta[1] = rnd.nextInt(4);
        }while (domandaCinquanta[0] == domandaCinquanta[1]);
        return domandaCinquanta;
    }

    float[] pubblico() {
        int favorita = rnd.nextInt(5) == 0
            ? (this.rispostaCorretta + 1 + rnd.nextInt(3)) % 4
            : this.rispostaCorretta;

        float[] domandaPubblico = new float[4];
        float somma = 0;
        for (int i = 0; i < 4; i++) {
            domandaPubblico[i] = 10 + rnd.nextInt(15) + (i == favorita ? 20 : 0);
            somma += domandaPubblico[i];
        }
        for (int i = 0; i < 4; i++) domandaPubblico[i] = domandaPubblico[i] * 100f / somma;
        domandaPubblico[3] += 100f - (domandaPubblico[0] + domandaPubblico[1] + domandaPubblico[2] + domandaPubblico[3]);
        return domandaPubblico;
    }
}


class GestoreDomande {

    Giocatore giocatore;
    Domanda[][] domande;
    int livelloCorrente;
    int cntDomande;

    GestoreDomande(Domanda[][] domande, Giocatore giocatore) {
        this.giocatore = (giocatore != null) ? giocatore : new Giocatore(null);
        this.domande = (domande != null) ? domande : new Domanda[0][];
        this.livelloCorrente = 0;
    }

    GestoreDomande(){
        this(null, null);
    }

    boolean validaRisposta (int scelta, int numeroDomanda){
        if(domande[livelloCorrente][numeroDomanda].verificaRisposta(scelta)){
            giocatore.aggiungiPunti(numeroDomanda);
            return true;
        }
        return false;
    }

    void importaDomande(){
        try (Scanner fileReader = new Scanner(new File("domande.csv"), "UTF-8")) {

            if (fileReader.hasNextLine()) fileReader.nextLine();

            while (fileReader.hasNextLine()) {
                String linea = fileReader.nextLine();
                if (linea.isBlank()) continue;

                String[] campi = linea.split(",", -1);
                if (campi.length < 7) {
                    System.out.println("Riga malformata ignorata: " + linea);
                    continue;
                }

                int livello, rispostaCorretta;
                try {
                    livello = Integer.parseInt(campi[0].trim());
                    rispostaCorretta = Integer.parseInt(campi[6].trim());
                } catch (NumberFormatException e) {
                    System.out.println("Riga malformata ignorata: " + linea);
                    continue;
                }
                if (livello < 0) continue;

                if (livello >= this.domande.length) {
                    Domanda[][] nuova = new Domanda[livello + 1][];
                    for (int i = 0; i < this.domande.length; i++) nuova[i] = this.domande[i];
                    this.domande = nuova;
                }
                if (this.domande[livello] == null) this.domande[livello] = new Domanda[0];

                String[] risposte = {
                    strip(campi[2]), strip(campi[3]),
                    strip(campi[4]), strip(campi[5])
                };
                Domanda domanda = new Domanda(livello, strip(campi[1]), risposte, rispostaCorretta);

                Domanda[] vecchio = this.domande[livello];
                this.domande[livello] = new Domanda[vecchio.length + 1];
                for (int i = 0; i < vecchio.length; i++) this.domande[livello][i] = vecchio[i];
                this.domande[livello][vecchio.length] = domanda;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Errore nella lettura del file");
        }
    }

    private static String strip(String s) {
        s = s.trim();
        if (s.length() >= 2 && s.startsWith("\"") && s.endsWith("\""))
            s = s.substring(1, s.length() - 1).replace("\"\"", "\"");
        return s;
    }

    void gioca(Scanner risposta){
        boolean continua = true;
        while (continua) {
            continua = validaRisposta(0, 0);
        }
    }

    void poneDomanda(){
        if (domande[livelloCorrente] == null || domande[livelloCorrente].length == 0) {
            System.out.println("Nessuna domanda per il livello " + livelloCorrente);
            return;
        }
        int random = Domanda.rnd.nextInt(domande[livelloCorrente].length);
        System.out.println(domande[livelloCorrente][random].stampaDomanda());
    }
}

public class ChiVuolEssereMilionario {
    public static void main(String[] args) {
        GestoreDomande gestoreDomande = new GestoreDomande();
        gestoreDomande.importaDomande();
        gestoreDomande.poneDomanda();
    }
}
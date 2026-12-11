package SupsiMiniProgetto1;
import java.util.Scanner;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;

class Domanda {
    int livelli = 3;
    int livello, rispostaCorretta;
    String domanda;
    String[] risposte; 

    Domanda (int livello, int rispostaCorretta, String domanda, String[] risposte){
        this.livello = (!(livello < 0) && !(livello > 2)) ? livello : (int) (Math.random() * livelli);
        this.rispostaCorretta = (!(rispostaCorretta < 0) && !(rispostaCorretta > 3)) ? rispostaCorretta : 0;
        this.domanda = (domanda != null) ? domanda : "Domanda";
        this.risposte = (risposte != null) ? risposte : new String[4];
    }

    String ottieniDomanda(){
        String temp = "";
        temp += this.domanda;
        temp += "\n1) "+ risposte[0];
        temp += "\n2) "+ risposte[1];
        temp += "\n3) "+ risposte[2];
        temp += "\n4) "+ risposte[3];
        return temp;
    }

    boolean verificaRisposta (int scelta){
        if (this.rispostaCorretta == (scelta-1))
            return true;
        return false;
    }
}

class Giocatore {
    String nome;
    int punteggio;

    Giocatore (String nome) {
        this.nome = (nome != null) ? nome : "Giocatore";
        this.punteggio = 0;
    }

    void aggiungiPunti (int numeroDomanda) {
        this.punteggio += 1000 * (numeroDomanda + 1);
    }
}

class GestoreDomande {
    Domanda[] domande;
    boolean[] poste;
    Giocatore giocatore;
    
    GestoreDomande(){}
    
    GestoreDomande(Domanda[] domande, Giocatore giocatore) {
        this.domande = (domande != null) ? domande : new Domanda[0];
        this.giocatore = (giocatore != null) ? giocatore : new Giocatore(null);
    }

    boolean rispostaPunti (int scelta, int numeroDomanda){
        if(domande[numeroDomanda].verificaRisposta(scelta)){
            giocatore.aggiungiPunti(numeroDomanda);
            return true;
        }
        return false;
    }


    void leggiCSV(Scanner scanner) {
        try (Scanner counter = new Scanner(new File("domande.csv"))) {
            int n = 0;
            while (counter.hasNextLine()) { counter.nextLine(); n++; }
            domande = new Domanda[n];
            poste = new boolean[n];
        } catch (FileNotFoundException e) {
            System.out.println("Errore nella lettura del file");
            return;
        }

        try (Scanner fileReader = new Scanner(new File("domande.csv"))) {
            int i = 0;
            String[] c = fileReader.nextLine().split(",");
            while (fileReader.hasNextLine()) {
                c = fileReader.nextLine().split(",");
                domande[i++] = new Domanda(
                    Integer.parseInt(c[0]),
                    Integer.parseInt(c[6]),
                    c[1],
                    new String[] {c[2], c[3], c[4], c[5]});
                System.out.println(domande[i-1].ottieniDomanda());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Errore nella lettura del file");
        }
    }

    void stampaDomanda(int livello){
        
    }

    void gioca(Scanner sc){
        boolean temp = true;
        while (temp) {

            temp = rispostaPunti(0, 0);
        }
    }
}

public class ChiVuolEssereMilionario {
    public static void main(String[] args) {
        GestoreDomande gdn = new GestoreDomande();
        Scanner sc = new Scanner(System.in);
        gdn.leggiCSV(sc);
        sc.close();
    }
}

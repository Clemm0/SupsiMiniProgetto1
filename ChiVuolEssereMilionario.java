import java.util.Scanner;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;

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
}


class GestoreDomande {

    final int NUMERI_LIVELLI = 3;

    Giocatore giocatore;
    Domanda[][] domande;
    
    
    GestoreDomande(Domanda[][] domande, Giocatore giocatore) {
        this.giocatore = (giocatore != null) ? giocatore : new Giocatore(null);
        this.domande = (domande != null) ? domande : new Domanda[NUMERI_LIVELLI][0];
    }

    GestoreDomande(){
        this(null, null);
    }

    // boolean validaRisposta (int scelta, int numeroDomanda){
    //     if(domande[numeroDomanda].verificaRisposta(scelta)){
    //         giocatore.aggiungiPunti(numeroDomanda);
    //         return true;
    //     }
    //     return false;
    // }



    // Importa i dati delle domande e le ordina in una matrice Domanda[livello][numero domanda]
    void importaDomande(){
        try (Scanner fileReader = new Scanner (new File ("domande.csv"))) {

            // Non importa la prima linea
            if (fileReader.hasNextLine()) {
                fileReader.nextLine();
            }

            while (fileReader.hasNextLine()) {
                String linea = fileReader.nextLine();
                String[] campi = linea.split(",");
                int livello = Integer.parseInt(campi[0]);
                String[] risposte = {campi[2], campi[3], campi[4], campi[5],}; 
                int rispostaCorretta = Integer.parseInt(campi[6]);
                Domanda domanda = new Domanda(livello, campi[1], risposte, rispostaCorretta);
                // aggiunge la domanda all'array di domande del suo proprio livello
                Domanda[] tempDomandeArray = this.domande[livello];
                this.domande[livello] = new Domanda[tempDomandeArray.length + 1];
                for(int i=0; i<tempDomandeArray.length; i++){
                    this.domande[livello][i] = tempDomandeArray[i];
                }
                this.domande[livello][tempDomandeArray.length] = domanda;
            }
        } catch (FileNotFoundException e) {
                System.out.println("Errore nella lettura del file");
            }
    }

    /* INIZIO: METODO PER IMPORTARE E CREARE UN ARRAY DI DOMANDE */
    // void leggiCSV() {
    //     try (Scanner counter = new Scanner(new File("domande.csv"))) {
    //         int n = 0;
    //         while (counter.hasNextLine()) { counter.nextLine(); n++; }
    //         domande = new Domanda[n];
    //     } catch (FileNotFoundException e) {
    //         System.out.println("Errore nella lettura del file");
    //         return;
    //     }

    //     try (Scanner fileReader = new Scanner(new File("domande.csv"))) {
    //         int i = 0;
    //         String[] c = fileReader.nextLine().split(",");
    //         while (fileReader.hasNextLine()) {
    //             c = fileReader.nextLine().split(",");
    //             domande[i++] = new Domanda(
    //                 Integer.parseInt(c[0]),
    //                 Integer.parseInt(c[6]),
    //                 c[1],
    //                 new String[] {c[2], c[3], c[4], c[5]});
    //             System.out.println(domande[i-1].stampaDomanda());
    //         }
    //     } catch (FileNotFoundException e) {
    //         System.out.println("Errore nella lettura del file");
    //     }
    // }
        /* FINE: METODO PER IMPORTARE E CREARE UN ARRAY DI DOMANDE */


    // void gioca(Scanner sc){
    //     boolean temp = true;
    //     while (temp) {

    //         temp = validaRisposta(0, 0);
    //     }
    // }
}

public class ChiVuolEssereMilionario {
    public static void main(String[] args) {
        GestoreDomande giocco = new GestoreDomande();

        giocco.importaDomande();

        //verifica import dati
        System.out.println(giocco.domande[0][0].domanda);
        System.out.println(giocco.domande[0][0].risposte[0]);
        System.out.println(giocco.domande[0][0].risposte[1]);
        System.out.println(giocco.domande[0][0].risposte[2]);
        System.out.println(giocco.domande[0][0].risposte[3]);
        System.out.println(giocco.domande[0][1].domanda);
        System.out.println(giocco.domande[0][2].domanda);
        System.out.println(giocco.domande[0][3].domanda);
        System.out.println(giocco.domande[1][0].domanda);
        System.out.println(giocco.domande[1][1].domanda);
        System.out.println(giocco.domande[1][2].domanda);
        System.out.println(giocco.domande[2][0].domanda);
        System.out.println(giocco.domande[2][1].domanda);
        System.out.println(giocco.domande[2][2].domanda);

    }
}

import java.util.*;
import java.io.*;

class Sokoban{
    public static void main(String [] args) throws Exception{
        FileInputStream fin = new FileInputStream(args[0]);
        FileOutputStream fout = new FileOutputStream(args[1]);
        List<Niveau> niveaux = new ArrayList<>();
        boolean OK = true;
        LecteurNiveaux lecteurNiveaux = new LecteurNiveaux(fin);
        RedacteurNiveaux redacteurNiveaux = new RedacteurNiveaux(fout);

        while(OK){
            Niveau niveau = lecteurNiveaux.lisProchainNiveau();
            if(niveau == null){ OK = false; }
            else { niveaux.add(niveau);}
        }

        System.out.println("Niveaux lues: " + niveaux.size());

        for(Niveau n: niveaux){
            n.afficher_niveau();
            redacteurNiveaux.ecrisNiveau(n);
        }
    }
}
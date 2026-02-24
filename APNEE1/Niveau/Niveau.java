import java.util.*;

class Niveau {

    // Attribus:

    private int lignes;
    private int colonnes;
    private String nom;
    private char[][] cases;
    private boolean pousseurAjoute = false;

    Niveau(int lignes, int colonnes){
        this.lignes = lignes;
        this.colonnes = colonnes;

        cases = new char[lignes][colonnes];
    }

    /** permet de fixer le nom d'un niveau */
    /* void fixeNom(String s){
        this.nom = s;
    } */
    void fixeNom(String s){
        this.nom = s.startsWith(";") ? s.substring(1).trim() : s;
    }


    /** supprime le contenu de la case à la ligne i et à la colonne j */
    void videCase(int i, int j){
        if (i < lignes && j < colonnes) {
            cases[i][j] = ' ';
        }
    }

    /** ajoute un mur à la case à la ligne i et à la colonne j */
    void ajouteMur(int i, int j){
        if(i < lignes && j < colonnes) cases[i][j] = '#';
        else System.out.println("Hors des limites du terrain");
    }

    /** ajoute un pousseur à la case à la ligne i et à la colonne j */
    void ajoutePousseur(int i, int j){
        if(!pousseurAjoute){
            if(i < lignes && j < colonnes){ cases[i][j] = '@'; pousseurAjoute = true; }
            else System.out.println("Hors des limites du terrain");
        } else { System.out.println("Pousseur deja Ajoute"); }
    }

    /** ajoute une Caisse à la case à la ligne i et à la colonne j */
    void ajouteCaisse(int i, int j){
        if(i < lignes && j < colonnes) cases[i][j] = '$';
        else System.out.println("Hors des limites du terrain");
    }

    /** ajoute un But à la case à la ligne i et à la colonne j */
    void ajouteBut(int i, int j){
        if(i < lignes && j < colonnes) cases[i][j] = '.';
        else System.out.println("Hors des limites du terrain");
    }

    /** ajoute un But à la case à la ligne i et à la colonne j */
    void ajouteButEtCaisse(int i, int j){
        if(i < lignes && j < colonnes) cases[i][j] = '*';
        else System.out.println("Hors des limites du terrain");
    }

    /** ajoute un But à la case à la ligne i et à la colonne j */
    void ajouteButEtPousseur(int i, int j){
        if(!pousseurAjoute){
            if(i < lignes && j < colonnes){ cases[i][j] = '+'; pousseurAjoute = true; }
            else System.out.println("Hors des limites du terrain");
        } else { System.out.println("Pousseur deja Ajoute"); }
    }

    /**renvoie le nombre lignes*/
    int lignes(){
        return lignes;
    }

    /**renvoie le nombre de colonnes*/
    int colonnes(){
        return colonnes;
    }
    
    /**renvoie le nom du niveau*/
    String nom(){
        return nom;
    }

    /** renvoie vrai si la case à la ligne i et à la colonne j est vide  */
    boolean estVide(int l, int c){
        return cases[l][c] == ' ';
    }

    /** renvoie vrai si la case à la ligne i et à la colonne j contient un mur. */
    boolean aMur(int l, int c){
        return cases[l][c] == '#';
    }
    
    /** renvoie vrai si la case à la ligne i et à la colonne j contient un but.  */
    boolean aBut(int l, int c) {
        return (cases[l][c] == '.' ||  cases[l][c] == '+' || cases[l][c] == '*');
    }
    
    /** renvoie vrai si la case à la ligne i et à la colonne j contient un pousseur.  */
    boolean aPousseur(int l, int c){
        return (cases[l][c] == '@' || cases[l][c] == '+');
    }
    /** renvoie vrai si la case à la ligne i et à la colonne j contient une caisse.  */
    boolean aCaisse(int l, int c){
        return (cases[l][c] == '$' || cases[l][c] == '*');
    }

    void afficher_niveau(){
        int lignes = lignes();
        int colonnes = colonnes();

        for(int i=0; i<lignes; i++){
            for(int j = 0; j<colonnes; j++){
                if(aBut(i, j) && aPousseur(i, j))System.out.print('+');
                else if(aBut(i, j) && aCaisse(i, j)) System.out.print('*');
                else if(estVide(i, j))   System.out.print(' ');
                else if(aMur(i, j))      System.out.print('#');
                else if(aBut(i, j))      System.out.print('.');
                else if(aCaisse(i, j))   System.out.print('$');
                else if(aPousseur(i, j)) System.out.print('@');
            }            
            System.out.println("");
        }
        System.out.println("; " + nom());
        System.out.println("");
    }
}
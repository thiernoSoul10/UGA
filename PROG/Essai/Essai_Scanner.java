import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

class Essai_Scanner {
    public static void main(String [] args) {
        Scanner my_scanner;
        String ligne;
        boolean OK = false;

        while(!OK){
            try {
                my_scanner = new Scanner(System.in);
                System.out.println("Saisissez un entier: ");
                int x = my_scanner.nextInt();
                System.out.println("Vous avez saisi l'entier : " + x);
                OK = true;
            } catch(InputMismatchException e){
                System.out.println("C'est un entier qu'il faut saisir");
            } catch (NoSuchElementException e){
                System.out.println("Aucune ligne saisie");
            }
        }
    }
}